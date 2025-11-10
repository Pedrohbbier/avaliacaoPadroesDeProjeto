/**
 * QUESTÃO 1: STRATEGY PATTERN - Risk Analysis System
 *
 * DESIGN DECISION: FinancialContext class
 *
 * This class represents the complex financial context shared among all risk algorithms.
 * It encapsulates multiple financial parameters required for risk calculations.
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of holding financial data
 * - OCP: Can be extended with new parameters without modifying existing code
 */
public class FinancialContext {
 private double portfolioValue;
 private double volatility;
 private double confidenceLevel;
 private int timeHorizonDays;
 private String currency;
 private double interestRate;

 public FinancialContext(double portfolioValue, double volatility,
 double confidenceLevel, int timeHorizonDays,
 String currency, double interestRate) {
 this.portfolioValue = portfolioValue;
 this.volatility = volatility;
 this.confidenceLevel = confidenceLevel;
 this.timeHorizonDays = timeHorizonDays;
 this.currency = currency;
 this.interestRate = interestRate;
 }

 // Getters
 public double getPortfolioValue() { return portfolioValue; }
 public double getVolatility() { return volatility; }
 public double getConfidenceLevel() { return confidenceLevel; }
 public int getTimeHorizonDays() { return timeHorizonDays; }
 public String getCurrency() { return currency; }
 public double getInterestRate() { return interestRate; }

 // Setters for dynamic updates
 public void setPortfolioValue(double portfolioValue) {
 this.portfolioValue = portfolioValue;
 }

 public void setVolatility(double volatility) {
 this.volatility = volatility;
 }

 public void setConfidenceLevel(double confidenceLevel) {
 this.confidenceLevel = confidenceLevel;
 }

 @Override
 public String toString() {
 return String.format(
 "FinancialContext[portfolio=%.2f %s, volatility=%.2f%%, confidence=%.2f%%, horizon=%d days, rate=%.2f%%]",
 portfolioValue, currency, volatility * 100, confidenceLevel * 100,
 timeHorizonDays, interestRate * 100
 );
 }
}
