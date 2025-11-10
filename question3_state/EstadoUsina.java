/**
 * QUESTION 3 - STATE PATTERN
 * 
 * Interface that defines the contract for all nuclear plant states.
 * 
 * DESIGN DECISION - State Pattern:
 * - We use the STATE pattern to encapsulate specific behaviors of each state.
 * - Each state implements its own transition rules and validations.
 * - This facilitates adding new states without modifying existing code (OCP - Open/Closed Principle).
 * 
 * DESIGN DECISION - Interface Segregation Principle (ISP):
 * - The interface defines only essential methods that all states must implement.
 * - Avoids forcing classes to implement methods they don't need.
 */
public interface EstadoUsina {
    
    /**
     * Tries to turn on the plant (transition to OPERACAO_NORMAL)
     * @param contexto The plant context
     * @return true if transition was allowed, false otherwise
     */
    boolean ligar(ContextoUsinaNuclear contexto);
    
    /**
     * Tries to turn off the plant (transition to DESLIGADA)
     * @param contexto The plant context
     * @return true if transition was allowed, false otherwise
     */
    boolean desligar(ContextoUsinaNuclear contexto);
    
    /**
     * Checks reactor conditions and performs automatic transitions if necessary
     * This method implements automatic transition rules based on:
     * - Temperature
     * - Pressure
     * - Radiation level
     * - Cooling system status
     * 
     * @param contexto The plant context
     */
    void verificarCondicoes(ContextoUsinaNuclear contexto);
    
    /**
     * Tries to activate maintenance mode
     * @param contexto The plant context
     * @return true if transition was allowed, false otherwise
     */
    boolean ativarManutencao(ContextoUsinaNuclear contexto);
    
    /**
     * Returns a description of the current state
     * @return String with state description
     */
    String getDescricaoEstado();
    
    /**
     * Returns the state name (as per exam specification)
     * @return State name in PORTUGUESE
     */
    String getNomeEstado();
}
