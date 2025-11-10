/**
 * QUESTÃO 4: CHAIN OF RESPONSIBILITY PATTERN - Document Validation
 *
 * DESIGN DECISION: Concrete Handler #5 - SEFAZ Validator
 *
 * Validates invoice with SEFAZ (Brazilian tax authority) online service.
 * Final validator in the chain.
 *
 * CHARACTERISTICS:
 * - CONDITIONAL: Only executes if previous validators passed (REQUIREMENT)
 * - Critical validator (final approval)
 * - No rollback needed (external service, read-only check)
 * - Timeout: 8000ms (longest - network call)
 *
 * REQUIREMENT: "Validator 5 must execute only if previous ones passed"
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of SEFAZ integration
 * - OCP: Can be extended with different SEFAZ endpoints/protocols
 */
public class SefazValidator extends ValidationHandler {

 public SefazValidator() {
 super(8000); // 8 second timeout (network call)
 }

 @Override
 protected ValidationResult validate(InvoiceDocument document, ValidationContext context) {
 System.out.println(" Validating with SEFAZ online service...");

 context.recordExecutedHandler(this);

 // Simulate network call to SEFAZ
 try {
 Thread.sleep(500); // Simulate network latency
 } catch (InterruptedException e) {
 Thread.currentThread().interrupt();
 }

 String docNumber = document.getDocumentNumber();

 // Dummy SEFAZ validation
 if (document.getXmlContent().contains("SEFAZ_REJECT")) {
 document.setSefazStatus("REJECTED");
 return new ValidationResult(false, getValidatorName(),
 "SEFAZ rejected invoice: Code 999 - General validation error");
 }

 // Successful authorization
 String authCode = "35" + System.currentTimeMillis() % 10000000;
 document.setSefazStatus("AUTHORIZED");

 return new ValidationResult(true, getValidatorName(),
 "Invoice authorized by SEFAZ - Authorization code: " + authCode);
 }

 @Override
 protected String getValidatorName() {
 return "SEFAZ Validator";
 }

 @Override
 protected boolean shouldSkip(ValidationContext context) {
 // REQUIREMENT: Only execute if all previous validators passed
 return !context.allPreviousPassed();
 }

 @Override
 protected boolean isCritical() {
 return true; // Critical - without SEFAZ approval, invoice is not valid
 }
}
