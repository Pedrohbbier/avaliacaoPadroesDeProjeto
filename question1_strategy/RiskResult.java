/**
 * QUESTÃO 1: STRATEGY PATTERN - Risk Analysis System
 *
 * DESIGN DECISION: RiskResult class
 *
 * This class encapsulates the result of a risk calculation.
 * It provides a consistent return type for all strategies.
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of holding risk calculation results
 */
public class RiskResult {
 private String algorithmUsed;
 private double riskValue;
 private String riskLevel; // HIGH, MEDIUM, LOW
 private String description;
 private long calculationTimeMs;

 public RiskResult(String algorithmUsed, double riskValue,
 String riskLevel, String description) {
 this.algorithmUsed = algorithmUsed;
 this.riskValue = riskValue;
 this.riskLevel = riskLevel;
 this.description = description;
 this.calculationTimeMs = System.currentTimeMillis();
 }

 public String getAlgorithmUsed() { return algorithmUsed; }
 public double getRiskValue() { return riskValue; }
 public String getRiskLevel() { return riskLevel; }
 public String getDescription() { return description; }
 public long getCalculationTimeMs() { return calculationTimeMs; }

 @Override
 public String toString() {
 return String.format(
 "\n=== RISK ANALYSIS RESULT ===\n" +
 "Algorithm: %s\n" +
 "Risk Value: %.2f\n" +
 "Risk Level: %s\n" +
 "Description: %s\n" +
 "===========================",
 algorithmUsed, riskValue, riskLevel, description
 );
 }
}
