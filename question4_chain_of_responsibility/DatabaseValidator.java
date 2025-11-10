import java.util.UUID;

/**
 * QUESTÃO 4: CHAIN OF RESPONSIBILITY PATTERN - Document Validation
 *
 * DESIGN DECISION: Concrete Handler #4 - Database Validator
 *
 * Checks for duplicate invoice numbers in database and saves document.
 *
 * CHARACTERISTICS:
 * - Modifies system state (saves to database)
 * - HAS ROLLBACK capability (REQUIREMENT)
 * - Not critical (can continue to check SEFAZ even if DB fails)
 * - Timeout: 6000ms
 *
 * REQUIREMENT: "Validator 4 must rollback database insertion if subsequent validators fail"
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of database validation and storage
 * - OCP: Can be extended with different database backends
 */
public class DatabaseValidator extends ValidationHandler {

 // Simulated database
 private static final java.util.Set<String> DATABASE = new java.util.HashSet<>();

 public DatabaseValidator() {
 super(6000); // 6 second timeout
 }

 @Override
 protected ValidationResult validate(InvoiceDocument document, ValidationContext context) {
 System.out.println(" Validating against database...");

 context.recordExecutedHandler(this);

 String docNumber = document.getDocumentNumber();

 // Check for duplicates
 if (DATABASE.contains(docNumber)) {
 return new ValidationResult(false, getValidatorName(),
 "Duplicate invoice number found in database: " + docNumber);
 }

 // Simulate database save
 String dbId = UUID.randomUUID().toString();
 DATABASE.add(docNumber);
 document.setSavedToDatabase(true);
 document.setDatabaseId(dbId);

 System.out.println(" -> Document saved to database with ID: " + dbId);

 return new ValidationResult(true, getValidatorName(),
 "Invoice saved to database successfully - ID: " + dbId);
 }

 @Override
 protected String getValidatorName() {
 return "Database Validator";
 }

 @Override
 public void rollback(InvoiceDocument document) {
 // REQUIREMENT: Rollback database insertion if subsequent validators fail
 if (document.isSavedToDatabase()) {
 String docNumber = document.getDocumentNumber();
 DATABASE.remove(docNumber);
 document.setSavedToDatabase(false);
 document.setDatabaseId(null);

 System.out.println(" [ROLLBACK] ROLLBACK: Removed invoice " + docNumber + " from database");
 }
 }
}
