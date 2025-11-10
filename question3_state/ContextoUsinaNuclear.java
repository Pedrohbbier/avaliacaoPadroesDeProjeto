/**
 * QUESTION 3 - STATE PATTERN
 * 
 * Context class for the nuclear plant.
 * 
 * DESIGN DECISION - Context (State Pattern):
 * - This class represents the Context in the State pattern.
 * - It maintains a reference to the current state and delegates state-specific behavior to it.
 * - Follows the Dependency Inversion Principle (DIP) - depends on the EstadoUsina interface, not concrete classes.
 * 
 * DESIGN DECISION - Memento Pattern Integration:
 * - Saves previous state to allow MANUTENCAO mode to restore it later.
 * - This implements the "override" requirement - maintenance temporarily overrides normal states.
 * 
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Manages state transitions and reactor data coordination
 * - OCP: Open for extension (new states) without modifying this class
 * - LSP: All states are substitutable through the EstadoUsina interface
 * - ISP: Interface has only necessary methods
 * - DIP: Depends on abstraction (EstadoUsina), not concrete implementations
 */
public class ContextoUsinaNuclear {
    private EstadoUsina estadoAtual;
    private EstadoUsina estadoAnterior;  // For maintenance mode override
    private DadosReator dadosReator;
    
    /**
     * Constructor - initializes with safe state (DESLIGADA)
     */
    public ContextoUsinaNuclear() {
        this.estadoAtual = new EstadoDesligada();
        this.estadoAnterior = null;
        this.dadosReator = new DadosReator();
    }
    
    /**
     * Sets the current state
     * This method is called by states to transition to other states
     */
    public void setEstado(EstadoUsina novoEstado) {
        this.estadoAtual = novoEstado;
    }
    
    /**
     * Gets the current state
     */
    public EstadoUsina getEstado() {
        return estadoAtual;
    }
    
    /**
     * Saves the current state before entering maintenance
     * This implements the Memento-like behavior for state restoration
     */
    public void salvarEstadoAnterior(EstadoUsina estado) {
        this.estadoAnterior = estado;
    }
    
    /**
     * Gets the previous state (used when exiting maintenance)
     */
    public EstadoUsina getEstadoAnterior() {
        return estadoAnterior;
    }
    
    /**
     * Gets the reactor data
     */
    public DadosReator getDadosReator() {
        return dadosReator;
    }
    
    // Delegated methods - Context delegates to current state
    
    public boolean ligar() {
        return estadoAtual.ligar(this);
    }
    
    public boolean desligar() {
        return estadoAtual.desligar(this);
    }
    
    public void verificarCondicoes() {
        estadoAtual.verificarCondicoes(this);
    }
    
    public boolean ativarManutencao() {
        return estadoAtual.ativarManutencao(this);
    }
    
    /**
     * Special method to exit maintenance mode
     * Only works if current state is MANUTENCAO
     */
    public boolean sairManutencao() {
        if (estadoAtual instanceof EstadoManutencao) {
            return ((EstadoManutencao) estadoAtual).sairManutencao(this);
        } else {
            System.out.println("ERROR: Not in maintenance mode.");
            return false;
        }
    }
    
    /**
     * Gets current state description
     */
    public String getDescricaoEstado() {
        return estadoAtual.getDescricaoEstado();
    }
    
    /**
     * Gets current state name
     */
    public String getNomeEstado() {
        return estadoAtual.getNomeEstado();
    }
    
    /**
     * Prints full plant status
     */
    public void imprimirStatus() {
        System.out.println("\n--- Plant Status ---");
        System.out.println("Current State: " + getNomeEstado());
        System.out.println("Description: " + getDescricaoEstado());
        System.out.println("Reactor Data: " + dadosReator.toString());
        System.out.println("--------------------\n");
    }
}

