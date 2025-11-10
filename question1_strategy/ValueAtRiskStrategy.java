/**
 * QUESTÃO 1: STRATEGY PATTERN - Risk Analysis System
 *
 * DESIGN DECISION: Concrete Strategy #1 - Value at Risk (VaR)
 *
 * This is a concrete implementation of the RiskAnalysisStrategy interface.
 * It implements the Value at Risk calculation algorithm.
 *
 * VaR is a statistical measure that quantifies the level of financial risk
 * within a portfolio over a specific time frame.
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of calculating VaR
 * - OCP: Can be extended without modifying other strategies
 * - LSP: Can be substituted wherever RiskAnalysisStrategy is expected
 */
public class ValueAtRiskStrategy implements RiskAnalysisStrategy {

 @Override
 public RiskResult calculateRisk(FinancialContext context) {
 // DUMMY CALCULATION (as per requirements)
 // Real VaR formula: VaR = Portfolio Value × Z-score × Volatility × √(Time Horizon)

 double portfolioValue = context.getPortfolioValue();
 double volatility = context.getVolatility();
 double confidenceLevel = context.getConfidenceLevel();
 int timeHorizon = context.getTimeHorizonDays();

 // Z-score approximation based on confidence level
 double zScore = confidenceLevel >= 0.99 ? 2.33 :
 confidenceLevel >= 0.95 ? 1.65 : 1.28;

 // VaR calculation (simplified)
 double var = portfolioValue * zScore * volatility * Math.sqrt(timeHorizon);

 String riskLevel = determineRiskLevel(var, portfolioValue);

 String description = String.format(
 "Value at Risk (VaR) Analysis: With %.0f%% confidence, " +
 "the maximum expected loss over %d days is %.2f %s. " +
 "This represents %.2f%% of the portfolio value.",
 confidenceLevel * 100, timeHorizon, var,
 context.getCurrency(), (var / portfolioValue) * 100
 );

 return new RiskResult(getAlgorithmName(), var, riskLevel, description);
 }

 @Override
 public String getAlgorithmName() {
 return "Value at Risk (VaR)";
 }

 private String determineRiskLevel(double var, double portfolioValue) {
 double riskPercentage = (var / portfolioValue) * 100;

 if (riskPercentage > 20) return "HIGH";
 if (riskPercentage > 10) return "MEDIUM";
 return "LOW";
 }
}
