/**
 * QUESTÃO 4: CHAIN OF RESPONSIBILITY PATTERN - Document Validation
 *
 * DESIGN DECISION: Concrete Handler #3 - Tax Rules Validator
 *
 * Validates and calculates fiscal taxes (ICMS, IPI, PIS, COFINS).
 *
 * CHARACTERISTICS:
 * - CONDITIONAL: Only executes if previous validators passed (REQUIREMENT)
 * - Not critical (can continue chain even if fails)
 * - No rollback needed (calculations stored but not committed)
 * - Timeout: 4000ms
 *
 * REQUIREMENT: "Validator 3 must execute only if previous ones passed"
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of tax calculation validation
 * - OCP: Can be extended with new tax rules without modifying validator
 */
public class TaxRulesValidator extends ValidationHandler {

 public TaxRulesValidator() {
 super(4000); // 4 second timeout
 }

 @Override
 protected ValidationResult validate(InvoiceDocument document, ValidationContext context) {
 System.out.println(" Validating tax calculations...");

 context.recordExecutedHandler(this);

 // Extract data from XML for tax calculation
 String xml = document.getXmlContent();

 // Dummy tax calculation
 double baseValue = 1000.0; // Would be extracted from XML

 // Calculate various taxes
 double icms = baseValue * 0.18; // 18% ICMS
 double ipi = baseValue * 0.10; // 10% IPI
 double pis = baseValue * 0.0165; // 1.65% PIS
 double cofins = baseValue * 0.076; // 7.6% COFINS

 // Store calculations in document
 document.addTaxCalculation("ICMS", icms);
 document.addTaxCalculation("IPI", ipi);
 document.addTaxCalculation("PIS", pis);
 document.addTaxCalculation("COFINS", cofins);

 // Check for calculation errors (dummy check)
 if (xml.contains("INVALID_TAX")) {
 return new ValidationResult(false, getValidatorName(),
 "Tax calculation error - ICMS rate invalid for state");
 }

 return new ValidationResult(true, getValidatorName(),
 String.format("Tax rules validated - Total taxes: R$ %.2f",
 icms + ipi + pis + cofins));
 }

 @Override
 protected String getValidatorName() {
 return "Tax Rules Validator";
 }

 @Override
 protected boolean shouldSkip(ValidationContext context) {
 // REQUIREMENT: Only execute if all previous validators passed
 return !context.allPreviousPassed();
 }
}
