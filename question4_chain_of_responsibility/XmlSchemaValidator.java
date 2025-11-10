/**
 * QUESTÃO 4: CHAIN OF RESPONSIBILITY PATTERN - Document Validation
 *
 * DESIGN DECISION: Concrete Handler #1 - XML Schema Validator
 *
 * Validates the XML structure against XSD schema.
 * This is the first validator in the chain and is CRITICAL.
 *
 * CHARACTERISTICS:
 * - Always executes (no conditional skip)
 * - Critical validator (failure stops chain)
 * - No rollback needed (read-only validation)
 * - Timeout: 5000ms
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of XML schema validation
 * - OCP: Can be extended without modifying other validators
 */
public class XmlSchemaValidator extends ValidationHandler {

 public XmlSchemaValidator() {
 super(5000); // 5 second timeout
 }

 @Override
 protected ValidationResult validate(InvoiceDocument document, ValidationContext context) {
 System.out.println(" Validating XML schema...");

 context.recordExecutedHandler(this);

 String xml = document.getXmlContent();

 // Dummy validation (check if XML is present and has basic structure)
 if (xml == null || xml.isEmpty()) {
 return new ValidationResult(false, getValidatorName(),
 "XML content is empty or null");
 }

 if (!xml.contains("<nfe>") || !xml.contains("</nfe>")) {
 return new ValidationResult(false, getValidatorName(),
 "Invalid XML structure - missing <nfe> root element");
 }

 // Simulate XSD validation
 if (xml.contains("INVALID_SCHEMA")) {
 return new ValidationResult(false, getValidatorName(),
 "XML does not conform to NF-e XSD schema");
 }

 return new ValidationResult(true, getValidatorName(),
 "XML structure valid according to NF-e schema v4.00");
 }

 @Override
 protected String getValidatorName() {
 return "XML Schema Validator";
 }

 @Override
 protected boolean isCritical() {
 return true; // Critical - if XML is invalid, no point continuing
 }
}
