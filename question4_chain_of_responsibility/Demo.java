/**
 * This demo shows:
 * 1. Successful validation through entire chain
 * 2. Circuit breaker tripping after 3 failures
 * 3. Conditional validation (validators 3 and 5 only if previous passed)
 * 4. Rollback mechanism (database rollback if subsequent validators fail)
 * 5. Individual timeouts per validator
 *
 * REQUIREMENTS VALIDATION:
 * - 5 specialized validators implemented
 * - Circuit breaker halts after 3 failures
 * - Conditional validation (skip validators based on previous results)
 * - Rollback capability for database validator
 * - Validators 3 and 5 execute only if previous passed
 * - Validator 4 rolls back if subsequent validators fail
 * - Individual timeout for each validator
 */
public class Demo {
 public static void main(String[] args) {
 System.out.println("--------------------------------------------------------------");
 System.out.println("4:");
 System.out.println("--------------------------------------------------------------");

 InvoiceValidationChain validationChain = new InvoiceValidationChain();

 // Scenario 1: Successful validation
 System.out.println("\n" + "=".repeat(60));
 System.out.println("SCENARIO 1: Successful Validation");
 System.out.println("All validators pass, document approved");
 System.out.println("=".repeat(60));

 InvoiceDocument validInvoice = new InvoiceDocument(
 "NFe-2024-001",
 "<nfe><header>Valid Invoice</header><items>...</items></nfe>",
 "CERT-ABC123-VALID-2026"
 );

 validationChain.validateDocument(validInvoice);

 // Scenario 2: XML Schema failure (first validator fails)
 System.out.println("\n\n" + "=".repeat(60));
 System.out.println("SCENARIO 2: XML Schema Validation Failure");
 System.out.println("First validator fails, chain stops (critical)");
 System.out.println("=".repeat(60));

 InvoiceDocument invalidXml = new InvoiceDocument(
 "NFe-2024-002",
 "<invalid>Missing nfe root</invalid>",
 "CERT-ABC123-VALID-2026"
 );

 validationChain.validateDocument(invalidXml);

 // Scenario 3: Certificate expiration
 System.out.println("\n\n" + "=".repeat(60));
 System.out.println("SCENARIO 3: Expired Digital Certificate");
 System.out.println("Second validator fails, chain stops (critical)");
 System.out.println("=".repeat(60));

 InvoiceDocument expiredCert = new InvoiceDocument(
 "NFe-2024-003",
 "<nfe><header>Invoice with expired cert</header></nfe>",
 "CERT-EXPIRED-2020"
 );

 validationChain.validateDocument(expiredCert);

 // Scenario 4: SEFAZ rejection with database rollback
 System.out.println("\n\n" + "=".repeat(60));
 System.out.println("SCENARIO 4: SEFAZ Rejection with Database Rollback");
 System.out.println("REQUIREMENT: Validator 4 rollback if subsequent fails");
 System.out.println("=".repeat(60));

 InvoiceDocument sefazReject = new InvoiceDocument(
 "NFe-2024-004",
 "<nfe><header>Invoice</header>SEFAZ_REJECT</nfe>",
 "CERT-ABC123-VALID-2026"
 );

 ValidationContext context = validationChain.validateDocument(sefazReject);

 // Verify rollback happened
 System.out.println("\n- Verification: Document saved to DB? " +
 sefazReject.isSavedToDatabase());
 System.out.println(" (Should be false due to rollback)");

 // Scenario 5: Circuit breaker - multiple failures
 System.out.println("\n\n" + "=".repeat(60));
 System.out.println("SCENARIO 5: Circuit Breaker Activation");
 System.out.println("REQUIREMENT: Halt chain after 3 failures");
 System.out.println("=".repeat(60));

 // Create chain that will fail multiple times
 InvoiceDocument multiFailDoc = new InvoiceDocument(
 "NFe-2024-005",
 "<nfe>INVALID_SCHEMA<header>Doc</header>INVALID_TAX</nfe>",
 "CERT-ABC123-VALID-2026"
 );

 validationChain.validateDocument(multiFailDoc);

 // Scenario 6: Duplicate invoice number
 System.out.println("\n\n" + "=".repeat(60));
 System.out.println("SCENARIO 6: Duplicate Invoice Detection");
 System.out.println("Database validator detects duplicate number");
 System.out.println("=".repeat(60));

 // Try to submit the same invoice number again
 InvoiceDocument duplicateDoc = new InvoiceDocument(
 "NFe-2024-001", // Same as scenario 1
 "<nfe><header>Duplicate attempt</header></nfe>",
 "CERT-ABC123-VALID-2026"
 );

 validationChain.validateDocument(duplicateDoc);
 }
}
