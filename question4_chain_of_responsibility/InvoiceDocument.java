import java.util.HashMap;
import java.util.Map;

/**
 * QUESTÃO 4: CHAIN OF RESPONSIBILITY PATTERN - Document Validation
 *
 * DESIGN DECISION: Document class
 *
 * Represents an electronic fiscal invoice (NF-e) being validated.
 * Contains all document data and tracks validation state.
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of holding document data and state
 */
public class InvoiceDocument {
 private String documentNumber;
 private String xmlContent;
 private String digitalCertificate;
 private Map<String, Double> taxCalculations;
 private boolean savedToDatabase;
 private String databaseId;
 private String sefazStatus;

 public InvoiceDocument(String documentNumber, String xmlContent,
 String digitalCertificate) {
 this.documentNumber = documentNumber;
 this.xmlContent = xmlContent;
 this.digitalCertificate = digitalCertificate;
 this.taxCalculations = new HashMap<>();
 this.savedToDatabase = false;
 }

 // Getters and Setters
 public String getDocumentNumber() { return documentNumber; }
 public String getXmlContent() { return xmlContent; }
 public String getDigitalCertificate() { return digitalCertificate; }
 public Map<String, Double> getTaxCalculations() { return taxCalculations; }
 public boolean isSavedToDatabase() { return savedToDatabase; }
 public String getDatabaseId() { return databaseId; }
 public String getSefazStatus() { return sefazStatus; }

 public void setXmlContent(String xmlContent) {
 this.xmlContent = xmlContent;
 }

 public void setSavedToDatabase(boolean saved) {
 this.savedToDatabase = saved;
 }

 public void setDatabaseId(String databaseId) {
 this.databaseId = databaseId;
 }

 public void setSefazStatus(String sefazStatus) {
 this.sefazStatus = sefazStatus;
 }

 public void addTaxCalculation(String taxType, double value) {
 this.taxCalculations.put(taxType, value);
 }

 @Override
 public String toString() {
 return String.format(
 "Invoice[number=%s, dbSaved=%s, sefaz=%s, taxes=%d]",
 documentNumber, savedToDatabase, sefazStatus, taxCalculations.size()
 );
 }
}
