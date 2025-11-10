/**
 * QUESTÃO 4: CHAIN OF RESPONSIBILITY PATTERN - Document Validation
 *
 * DESIGN DECISION: Chain Builder/Coordinator
 *
 * This class builds and coordinates the validation chain.
 * Provides a clean interface for clients and handles rollback logic.
 *
 * KEY RESPONSIBILITIES:
 * - Build the validation chain with proper order
 * - Execute validation with circuit breaker
 * - Handle rollback when subsequent validators fail (REQUIREMENT)
 * - Provide summary of validation results
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of coordinating validation chain
 * - OCP: New validators can be added to chain without modifying this class
 * - DIP: Depends on ValidationHandler abstraction
 */
public class InvoiceValidationChain {

 private ValidationHandler firstHandler;

 public InvoiceValidationChain() {
 buildChain();
 }

 /**
 * Builds the validation chain with proper order.
 *
 * CHAIN ORDER (as per requirements):
 * 1. XML Schema Validator (critical)
 * 2. Digital Certificate Validator (critical)
 * 3. Tax Rules Validator (conditional - only if previous passed)
 * 4. Database Validator (has rollback capability)
 * 5. SEFAZ Validator (conditional - only if previous passed, critical)
 */
 private void buildChain() {
 // Create validators
 ValidationHandler xmlValidator = new XmlSchemaValidator();
 ValidationHandler certValidator = new DigitalCertificateValidator();
 ValidationHandler taxValidator = new TaxRulesValidator();
 ValidationHandler dbValidator = new DatabaseValidator();
 ValidationHandler sefazValidator = new SefazValidator();

 // Build chain
 xmlValidator
 .setNext(certValidator)
 .setNext(taxValidator)
 .setNext(dbValidator)
 .setNext(sefazValidator);

 firstHandler = xmlValidator;
 }

 /**
 * Validates an invoice document through the entire chain.
 *
 * FEATURES IMPLEMENTED:
 * - Circuit breaker (stops after 3 failures)
 * - Conditional validation (validators 3 and 5)
 * - Rollback (validator 4 if subsequent fail)
 * - Individual timeouts per validator
 *
 * @param document Document to validate
 * @return ValidationContext with all results
 */
 public ValidationContext validateDocument(InvoiceDocument document) {
 System.out.println("\n--------------------------------------------------------------");
 System.out.println("--------------------------------------------------------------");
 System.out.println("Document: " + document.getDocumentNumber());
 System.out.println();

 ValidationContext context = new ValidationContext();

 // Execute chain
 ValidationResult finalResult = firstHandler.handle(document, context);

 // REQUIREMENT: Rollback database if subsequent validations failed
 handleRollback(document, context);

 // Print summary
 printSummary(context, finalResult);

 return context;
 }

 /**
 * REQUIREMENT: "Validator 4 must rollback if subsequent validators fail"
 *
 * This method checks if database validator succeeded but later validators failed.
 * If so, it triggers rollback of the database insertion.
 */
 private void handleRollback(InvoiceDocument document, ValidationContext context) {
 boolean dbValidatorPassed = false;
 boolean laterValidatorFailed = false;
 ValidationHandler dbHandler = null;

 for (int i = 0; i < context.getResults().size(); i++) {
 ValidationResult result = context.getResults().get(i);

 if (result.getValidatorName().equals("Database Validator")) {
 dbValidatorPassed = result.isSuccess();
 if (i < context.getExecutedHandlers().size()) {
 dbHandler = context.getExecutedHandlers().get(i);
 }
 } else if (dbValidatorPassed && !result.isSuccess()) {
 laterValidatorFailed = true;
 break;
 }
 }

 // Perform rollback if needed
 if (dbValidatorPassed && laterValidatorFailed && dbHandler != null) {
 System.out.println("\nWARNING: Subsequent validator failed after database save!");
 dbHandler.rollback(document);
 }
 }

 /**
 * Prints validation summary.
 */
 private void printSummary(ValidationContext context, ValidationResult finalResult) {
 System.out.println("\n" + "--------------------------------------------------------------".repeat(60));
 System.out.println("VALIDATION SUMMARY");
 System.out.println("--------------------------------------------------------------".repeat(60));

 int passed = 0;
 int failed = 0;
 long totalTime = 0;

 for (ValidationResult result : context.getResults()) {
 if (result.isSuccess()) passed++;
 else failed++;
 totalTime += result.getExecutionTimeMs();
 }

 System.out.println("Total Validators Executed: " + context.getResults().size());
 System.out.println("Passed: " + passed);
 System.out.println("Failed: " + failed);
 System.out.println("Total Execution Time: " + totalTime + "ms");

 if (context.isCircuitBreakerTripped()) {
 System.out.println("\n[EMERGENCY] CIRCUIT BREAKER: TRIPPED");
 System.out.println(" (Chain halted after 3 failures)");
 }

 if (finalResult.isSuccess() && !context.isCircuitBreakerTripped()) {
 System.out.println("\n OVERALL RESULT: APPROVED");
 System.out.println(" Invoice validated successfully!");
 } else {
 System.out.println("\n OVERALL RESULT: REJECTED");
 System.out.println(" Invoice validation failed!");
 }

 System.out.println("--------------------------------------------------------------".repeat(60));
 }
}
