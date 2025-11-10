/**
 * QUESTÃO 4: CHAIN OF RESPONSIBILITY PATTERN - Document Validation
 *
 * DESIGN DECISION: ValidationResult class
 *
 * Encapsulates the result of a validation operation.
 * Provides detailed information about success/failure.
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of holding validation results
 */
public class ValidationResult {
 private boolean success;
 private String validatorName;
 private String message;
 private long executionTimeMs;
 private boolean timedOut;

 public ValidationResult(boolean success, String validatorName, String message) {
 this.success = success;
 this.validatorName = validatorName;
 this.message = message;
 this.timedOut = false;
 }

 public boolean isSuccess() { return success; }
 public String getValidatorName() { return validatorName; }
 public String getMessage() { return message; }
 public long getExecutionTimeMs() { return executionTimeMs; }
 public boolean isTimedOut() { return timedOut; }

 public void setExecutionTimeMs(long timeMs) {
 this.executionTimeMs = timeMs;
 }

 public void setTimedOut(boolean timedOut) {
 this.timedOut = timedOut;
 }

 @Override
 public String toString() {
 String status = success ? "- PASSED" : "✗ FAILED";
 String timeoutInfo = timedOut ? " [TIMEOUT]" : "";
 return String.format("%s - %s: %s (%dms)%s",
 status, validatorName, message, executionTimeMs, timeoutInfo);
 }
}
