/**
 * QUESTÃO 1: STRATEGY PATTERN - Risk Analysis System
 *
 * DESIGN DECISION: Context Class
 *
 * This is the Context class in the Strategy pattern.
 * It maintains a reference to a Strategy object and delegates the algorithm execution to it.
 *
 * KEY FEATURE: Allows changing the algorithm at runtime (requirement)
 *
 * PATTERN JUSTIFICATION - WHY THIS DESIGN:
 * 1. Client (RiskAnalyzer) doesn't need to know implementation details (requirement met)
 * 2. Strategy can be changed dynamically via setStrategy() (requirement met)
 * 3. All strategies share the same FinancialContext (requirement met)
 * 4. Adding new algorithms doesn't require changing this class (OCP)
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Single responsibility of coordinating risk analysis
 * - OCP: Open for new strategies, closed for modification
 * - DIP: Depends on RiskAnalysisStrategy abstraction, not concrete implementations
 * - LSP: Any RiskAnalysisStrategy implementation can be used interchangeably
 */
public class RiskAnalyzer {
 // Strategy reference - can be changed at runtime
 private RiskAnalysisStrategy strategy;
 private FinancialContext context;

 /**
 * Constructor with initial strategy.
 *
 * @param strategy Initial risk analysis algorithm
 * @param context Financial context for calculations
 */
 public RiskAnalyzer(RiskAnalysisStrategy strategy, FinancialContext context) {
 this.strategy = strategy;
 this.context = context;
 }

 /**
 * CRITICAL METHOD: Allows changing strategy at runtime (requirement)
 *
 * This demonstrates the core benefit of Strategy Pattern:
 * algorithms can be swapped without the client knowing implementation details.
 *
 * @param strategy New risk analysis algorithm to use
 */
 public void setStrategy(RiskAnalysisStrategy strategy) {
 System.out.println("\n[STRATEGY CHANGE] Switching to: " + strategy.getAlgorithmName());
 this.strategy = strategy;
 }

 /**
 * Updates the financial context for analysis.
 * Allows dynamic changes to parameters without recreating the analyzer.
 *
 * @param context New financial context
 */
 public void updateContext(FinancialContext context) {
 this.context = context;
 }

 /**
 * Executes the currently selected risk analysis algorithm.
 * This method delegates to the strategy without knowing its implementation.
 *
 * @return RiskResult containing the analysis output
 */
 public RiskResult analyzeRisk() {
 if (strategy == null) {
 throw new IllegalStateException("No risk analysis strategy set!");
 }

 System.out.println("\n[ANALYZING] Using: " + strategy.getAlgorithmName());
 System.out.println("[CONTEXT] " + context);

 long startTime = System.currentTimeMillis();
 RiskResult result = strategy.calculateRisk(context);
 long endTime = System.currentTimeMillis();

 System.out.println("[COMPLETED] Analysis took " + (endTime - startTime) + "ms");

 return result;
 }

 /**
 * Returns the name of the currently active strategy.
 * Useful for logging and debugging.
 */
 public String getCurrentStrategyName() {
 return strategy != null ? strategy.getAlgorithmName() : "None";
 }

 public FinancialContext getContext() {
 return context;
 }
}
