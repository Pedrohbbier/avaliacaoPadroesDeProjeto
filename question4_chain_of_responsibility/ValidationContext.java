import java.util.ArrayList;
import java.util.List;

/**
 * QUESTÃO 4: CHAIN OF RESPONSIBILITY PATTERN - Document Validation
 *
 * DESIGN DECISION: ValidationContext class
 *
 * Maintains state across the validation chain.
 * Implements circuit breaker pattern and tracks validation history.
 *
 * KEY RESPONSIBILITIES:
 * - Track failure count for circuit breaker
 * - Maintain validation history
 * - Store handlers for rollback capability
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of managing validation state
 */
public class ValidationContext {
 private int failureCount;
 private boolean circuitBreakerTripped;
 private List<ValidationResult> results;
 private List<ValidationHandler> executedHandlers;

 public ValidationContext() {
 this.failureCount = 0;
 this.circuitBreakerTripped = false;
 this.results = new ArrayList<>();
 this.executedHandlers = new ArrayList<>();
 }

 public void incrementFailureCount() {
 this.failureCount++;
 }

 public int getFailureCount() {
 return failureCount;
 }

 public void tripCircuitBreaker() {
 this.circuitBreakerTripped = true;
 }

 public boolean isCircuitBreakerTripped() {
 return circuitBreakerTripped;
 }

 public void recordResult(ValidationResult result) {
 this.results.add(result);
 }

 public List<ValidationResult> getResults() {
 return results;
 }

 public void recordExecutedHandler(ValidationHandler handler) {
 this.executedHandlers.add(handler);
 }

 public List<ValidationHandler> getExecutedHandlers() {
 return executedHandlers;
 }

 /**
 * Checks if previous validations all passed.
 * Used for conditional execution.
 */
 public boolean allPreviousPassed() {
 for (ValidationResult result : results) {
 if (!result.isSuccess()) {
 return false;
 }
 }
 return true;
 }
}
