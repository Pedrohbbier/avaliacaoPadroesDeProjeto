/**
 * QUESTÃO 4: CHAIN OF RESPONSIBILITY PATTERN - Document Validation
 *
 * DESIGN DECISION: Handler Abstract Class
 *
 * This is the base handler in the Chain of Responsibility pattern.
 * It defines the structure for all validators in the chain.
 *
 * PATTERN JUSTIFICATION - WHY CHAIN OF RESPONSIBILITY:
 * 1. Multiple validators need to process document sequentially (requirement)
 * 2. Each validator is independent and focused (SRP)
 * 3. Chain can be dynamically modified (add/remove validators)
 * 4. Supports conditional execution (skip validators based on conditions)
 * 5. Enables circuit breaker and rollback mechanisms
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Each validator has single validation responsibility
 * - OCP: New validators can be added without modifying existing ones
 * - DIP: Client depends on this abstraction, not concrete validators
 */
public abstract class ValidationHandler {
 protected ValidationHandler nextHandler;
 protected int timeoutMs;

 public ValidationHandler(int timeoutMs) {
 this.timeoutMs = timeoutMs;
 }

 /**
 * Sets the next handler in the chain.
 *
 * @param handler Next validator in the chain
 * @return The next handler (for fluent chaining)
 */
 public ValidationHandler setNext(ValidationHandler handler) {
 this.nextHandler = handler;
 return handler;
 }

 /**
 * Processes the document through the validation chain.
 * This is the Template Method that coordinates validation.
 *
 * @param document Document to validate
 * @param context Validation context with circuit breaker state
 * @return ValidationResult
 */
 public final ValidationResult handle(InvoiceDocument document, ValidationContext context) {
 // Check circuit breaker
 if (context.isCircuitBreakerTripped()) {
 return new ValidationResult(false, getValidatorName(),
 "Circuit breaker tripped - validation chain halted");
 }

 // Check if this validator should be skipped
 if (shouldSkip(context)) {
 System.out.println(" [SKIP] Skipping " + getValidatorName() + " (conditional skip)");
 return passToNext(document, context);
 }

 // Execute validation with timeout
 long startTime = System.currentTimeMillis();
 ValidationResult result = executeWithTimeout(document, context);
 long endTime = System.currentTimeMillis();

 result.setExecutionTimeMs(endTime - startTime);

 System.out.println(" " + result);

 // Update context
 context.recordResult(result);

 // Handle failure
 if (!result.isSuccess()) {
 context.incrementFailureCount();

 // Check if circuit breaker should trip
 if (context.getFailureCount() >= 3) {
 context.tripCircuitBreaker();
 System.out.println(" [EMERGENCY] CIRCUIT BREAKER TRIPPED after 3 failures!");
 return result;
 }

 // If this is a critical validator, stop chain
 if (isCritical()) {
 System.out.println(" WARNING: Critical validator failed - halting chain");
 return result;
 }
 }

 // Pass to next handler
 return passToNext(document, context);
 }

 /**
 * Executes validation with timeout enforcement.
 */
 private ValidationResult executeWithTimeout(InvoiceDocument document,
 ValidationContext context) {
 // In a real system, this would use ExecutorService with timeout
 // For this demo, we simulate timeout checking
 long startTime = System.currentTimeMillis();

 ValidationResult result = validate(document, context);

 long elapsed = System.currentTimeMillis() - startTime;
 if (elapsed > timeoutMs) {
 result.setTimedOut(true);
 return new ValidationResult(false, getValidatorName(),
 "Validation timed out after " + timeoutMs + "ms");
 }

 return result;
 }

 /**
 * Passes document to next handler in chain.
 */
 private ValidationResult passToNext(InvoiceDocument document, ValidationContext context) {
 if (nextHandler != null) {
 return nextHandler.handle(document, context);
 }

 // End of chain - all validations passed
 return new ValidationResult(true, "Chain Complete",
 "All validations completed successfully");
 }

 /**
 * Abstract method - concrete validators implement their validation logic here.
 *
 * @param document Document to validate
 * @param context Validation context
 * @return ValidationResult
 */
 protected abstract ValidationResult validate(InvoiceDocument document,
 ValidationContext context);

 /**
 * Returns the name of this validator.
 */
 protected abstract String getValidatorName();

 /**
 * Determines if this validator should be skipped based on context.
 * Override in subclasses for conditional execution.
 *
 * @param context Validation context
 * @return true if this validator should be skipped
 */
 protected boolean shouldSkip(ValidationContext context) {
 return false;
 }

 /**
 * Indicates if this is a critical validator.
 * If critical validator fails, the entire chain stops.
 *
 * @return true if critical
 */
 protected boolean isCritical() {
 return false;
 }

 /**
 * Performs rollback of changes made by this validator.
 * Override in validators that modify the document or system state.
 *
 * @param document Document to rollback
 */
 public void rollback(InvoiceDocument document) {
 // Default: no rollback needed
 }
}
