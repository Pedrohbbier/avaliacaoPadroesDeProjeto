/**
 * QUESTÃO 1: STRATEGY PATTERN - Risk Analysis System
 *
 * DESIGN DECISION: Concrete Strategy #2 - Expected Shortfall (ES)
 *
 * This is a concrete implementation of the RiskAnalysisStrategy interface.
 * It implements the Expected Shortfall (also known as Conditional VaR) calculation.
 *
 * ES measures the expected loss given that the loss exceeds the VaR threshold.
 * It provides a more comprehensive risk measure than VaR alone.
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of calculating Expected Shortfall
 * - OCP: Can be extended without modifying other strategies
 * - LSP: Can be substituted wherever RiskAnalysisStrategy is expected
 */
public class ExpectedShortfallStrategy implements RiskAnalysisStrategy {

 @Override
 public RiskResult calculateRisk(FinancialContext context) {
 // DUMMY CALCULATION (as per requirements)
 // Real ES is the average of losses exceeding VaR
 // ES is always greater than or equal to VaR

 double portfolioValue = context.getPortfolioValue();
 double volatility = context.getVolatility();
 double confidenceLevel = context.getConfidenceLevel();
 int timeHorizon = context.getTimeHorizonDays();

 // ES multiplier (typically 1.2-1.5 times VaR)
 double esMultiplier = 1.3;

 // Z-score for ES calculation
 double zScore = confidenceLevel >= 0.99 ? 2.33 :
 confidenceLevel >= 0.95 ? 1.65 : 1.28;

 // Expected Shortfall calculation (simplified)
 double expectedShortfall = portfolioValue * zScore * volatility *
 Math.sqrt(timeHorizon) * esMultiplier;

 String riskLevel = determineRiskLevel(expectedShortfall, portfolioValue);

 String description = String.format(
 "Expected Shortfall (ES/CVaR) Analysis: In the worst %.0f%% of cases " +
 "(beyond VaR threshold), the average expected loss over %d days is %.2f %s. " +
 "This tail risk represents %.2f%% of the portfolio value. " +
 "ES provides a more conservative risk estimate than VaR.",
 (1 - confidenceLevel) * 100, timeHorizon, expectedShortfall,
 context.getCurrency(), (expectedShortfall / portfolioValue) * 100
 );

 return new RiskResult(getAlgorithmName(), expectedShortfall, riskLevel, description);
 }

 @Override
 public String getAlgorithmName() {
 return "Expected Shortfall (ES/CVaR)";
 }

 private String determineRiskLevel(double es, double portfolioValue) {
 double riskPercentage = (es / portfolioValue) * 100;

 if (riskPercentage > 25) return "HIGH";
 if (riskPercentage > 12) return "MEDIUM";
 return "LOW";
 }
}
