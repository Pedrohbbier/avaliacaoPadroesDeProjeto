/**
 * QUESTÃO 1: STRATEGY PATTERN - Risk Analysis System
 *
 * DESIGN DECISION: Strategy Interface
 *
 * This is the Strategy interface that defines the contract for all risk calculation algorithms.
 * Each concrete strategy implements this interface with its specific algorithm.
 *
 * PATTERN JUSTIFICATION - WHY STRATEGY PATTERN:
 * 1. Algorithms need to be interchangeable at runtime (requirement)
 * 2. Client should not know implementation details (requirement)
 * 3. All algorithms share the same context but implement different calculations
 * 4. New algorithms can be added without modifying existing code (OCP)
 *
 * SOLID PRINCIPLES APPLIED:
 * - DIP (Dependency Inversion Principle): High-level RiskAnalyzer depends on this
 * abstraction, not on concrete implementations
 * - ISP (Interface Segregation Principle): Single, focused interface with one method
 * - OCP (Open/Closed Principle): New strategies can be added without modifying this interface
 */
public interface RiskAnalysisStrategy {
 /**
 * Calculates risk metric based on the provided financial context.
 *
 * @param context Complex financial context with all necessary parameters
 * @return RiskResult containing the calculated risk metrics
 */
 RiskResult calculateRisk(FinancialContext context);

 /**
 * Returns the name of the risk analysis algorithm.
 * Useful for logging and reporting purposes.
 */
 String getAlgorithmName();
}
