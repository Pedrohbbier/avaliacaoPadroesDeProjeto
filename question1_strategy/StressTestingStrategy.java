/**
 * QUESTÃO 1: STRATEGY PATTERN - Risk Analysis System
 *
 * DESIGN DECISION: Concrete Strategy #3 - Stress Testing
 *
 * This is a concrete implementation of the RiskAnalysisStrategy interface.
 * It implements Stress Testing analysis which evaluates portfolio performance
 * under extreme market conditions.
 *
 * Stress Testing simulates worst-case scenarios to assess potential losses
 * during market crises or black swan events.
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of calculating stress test scenarios
 * - OCP: Can be extended without modifying other strategies
 * - LSP: Can be substituted wherever RiskAnalysisStrategy is expected
 */
public class StressTestingStrategy implements RiskAnalysisStrategy {

 @Override
 public RiskResult calculateRisk(FinancialContext context) {
 // DUMMY CALCULATION (as per requirements)
 // Real Stress Testing simulates extreme market conditions
 // Examples: 2008 financial crisis, COVID-19 crash, etc.

 double portfolioValue = context.getPortfolioValue();
 double volatility = context.getVolatility();
 double interestRate = context.getInterestRate();

 // Stress scenario: Extreme market crash
 // Simulate: 3x normal volatility + 50% increase in rates
 double stressVolatility = volatility * 3.0;
 double stressRateImpact = interestRate * 1.5;

 // Stress loss calculation (worst-case scenario)
 double stressLoss = portfolioValue * (stressVolatility + stressRateImpact * 0.5);

 // Additional factor for systemic risk
 double systemicRiskMultiplier = 1.2;
 double totalStressLoss = stressLoss * systemicRiskMultiplier;

 String riskLevel = determineRiskLevel(totalStressLoss, portfolioValue);

 String description = String.format(
 "Stress Testing Analysis: Under extreme market conditions " +
 "(3x volatility spike + 50%% rate increase + systemic risk), " +
 "potential maximum loss is %.2f %s, representing %.2f%% of portfolio. " +
 "Scenario models: Financial crisis, market crash, liquidity freeze. " +
 "Current portfolio shows %s resilience to stress events.",
 totalStressLoss, context.getCurrency(),
 (totalStressLoss / portfolioValue) * 100,
 riskLevel.equals("LOW") ? "STRONG" :
 riskLevel.equals("MEDIUM") ? "MODERATE" : "WEAK"
 );

 return new RiskResult(getAlgorithmName(), totalStressLoss, riskLevel, description);
 }

 @Override
 public String getAlgorithmName() {
 return "Stress Testing";
 }

 private String determineRiskLevel(double stressLoss, double portfolioValue) {
 double riskPercentage = (stressLoss / portfolioValue) * 100;

 if (riskPercentage > 40) return "HIGH";
 if (riskPercentage > 20) return "MEDIUM";
 return "LOW";
 }
}
