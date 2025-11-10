import java.time.LocalDate;

/**
 * QUESTÃO 4: CHAIN OF RESPONSIBILITY PATTERN - Document Validation
 *
 * DESIGN DECISION: Concrete Handler #2 - Digital Certificate Validator
 *
 * Validates digital certificate (expiration and revocation status).
 * Second validator in the chain, also CRITICAL.
 *
 * CHARACTERISTICS:
 * - Always executes (no conditional skip)
 * - Critical validator (failure stops chain)
 * - No rollback needed (read-only validation)
 * - Timeout: 3000ms
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of certificate validation
 * - OCP: Can be extended without modifying other validators
 */
public class DigitalCertificateValidator extends ValidationHandler {

 public DigitalCertificateValidator() {
 super(3000); // 3 second timeout
 }

 @Override
 protected ValidationResult validate(InvoiceDocument document, ValidationContext context) {
 System.out.println(" Validating digital certificate...");

 context.recordExecutedHandler(this);

 String certificate = document.getDigitalCertificate();

 // Check certificate exists
 if (certificate == null || certificate.isEmpty()) {
 return new ValidationResult(false, getValidatorName(),
 "Digital certificate not provided");
 }

 // Check expiration (dummy check)
 if (certificate.contains("EXPIRED")) {
 return new ValidationResult(false, getValidatorName(),
 "Digital certificate has expired");
 }

 // Check revocation (dummy check)
 if (certificate.contains("REVOKED")) {
 return new ValidationResult(false, getValidatorName(),
 "Digital certificate has been revoked");
 }

 // Simulate successful validation
 return new ValidationResult(true, getValidatorName(),
 "Certificate valid - Expires: 2026-12-31, Status: Active");
 }

 @Override
 protected String getValidatorName() {
 return "Digital Certificate Validator";
 }

 @Override
 protected boolean isCritical() {
 return true; // Critical - invalid certificate means document is not legally valid
 }
}
