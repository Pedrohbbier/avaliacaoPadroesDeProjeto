/**
 *
 * This demo shows:
 * 1. Creating a risk analyzer with an initial strategy
 * 2. Changing strategies at runtime (KEY REQUIREMENT)
 * 3. Using the same financial context across different algorithms
 * 4. How the client doesn't need to know implementation details
 *
 * REQUIREMENTS VALIDATION:
 * - Algorithms are interchangeable at runtime
 * - Algorithms share complex context with multiple parameters
 * - Algorithm can be changed based on business needs
 * - Client doesn't know implementation details
 * - 3 different algorithms implemented (VaR, ES, Stress Testing)
 */
public class Demo {
 public static void main(String[] args) {
 System.out.println("--------------------------------------------------------------");
 System.out.println("1:");
 System.out.println("--------------------------------------------------------------");

 // Create complex financial context (shared by all strategies)
 FinancialContext context = new FinancialContext(
 1_000_000.0, // Portfolio value: $1M
 0.15, // Volatility: 15%
 0.95, // Confidence level: 95%
 10, // Time horizon: 10 days
 "USD", // Currency
 0.05 // Interest rate: 5%
 );

 System.out.println("\nFinancial Context Created:");
 System.out.println(context);

 // Scenario 1: Start with Value at Risk strategy
 System.out.println("\n--------------------------------------------------------------");
 System.out.println("SCENARIO 1: Initial Analysis with Value at Risk");
 System.out.println("--------------------------------------------------------------");

 RiskAnalysisStrategy varStrategy = new ValueAtRiskStrategy();
 RiskAnalyzer analyzer = new RiskAnalyzer(varStrategy, context);

 RiskResult result1 = analyzer.analyzeRisk();
 System.out.println(result1);

 // Scenario 2: Change strategy at runtime to Expected Shortfall
 System.out.println("\n--------------------------------------------------------------");
 System.out.println("SCENARIO 2: Runtime Strategy Change (Business Decision)");
 System.out.println("Reason: Management wants more conservative risk estimate");
 System.out.println("--------------------------------------------------------------");

 RiskAnalysisStrategy esStrategy = new ExpectedShortfallStrategy();
 analyzer.setStrategy(esStrategy); // RUNTIME CHANGE - KEY REQUIREMENT

 RiskResult result2 = analyzer.analyzeRisk();
 System.out.println(result2);

 // Scenario 3: Change to Stress Testing for crisis scenario
 System.out.println("\n--------------------------------------------------------------");
 System.out.println("SCENARIO 3: Another Runtime Change (Crisis Planning)");
 System.out.println("Reason: Board requires stress test for regulatory compliance");
 System.out.println("--------------------------------------------------------------");

 RiskAnalysisStrategy stressStrategy = new StressTestingStrategy();
 analyzer.setStrategy(stressStrategy); // RUNTIME CHANGE AGAIN

 RiskResult result3 = analyzer.analyzeRisk();
 System.out.println(result3);

 // Scenario 4: Update context and rerun with different parameters
 System.out.println("\n--------------------------------------------------------------");
 System.out.println("SCENARIO 4: Context Update + Strategy Reuse");
 System.out.println("Market conditions changed - increased volatility");
 System.out.println("--------------------------------------------------------------");

 FinancialContext updatedContext = new FinancialContext(
 1_000_000.0,
 0.25, // Volatility increased to 25% (market turmoil)
 0.99, // Higher confidence level required: 99%
 30, // Longer horizon: 30 days
 "USD",
 0.07 // Interest rate increased to 7%
 );

 analyzer.updateContext(updatedContext);
 RiskResult result4 = analyzer.analyzeRisk();
 System.out.println(result4);
 }
}
