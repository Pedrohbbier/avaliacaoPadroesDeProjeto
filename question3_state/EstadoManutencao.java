/**
 * QUESTION 3 - STATE PATTERN
 * 
 * State: MANUTENCAO
 * 
 * DESIGN DECISION:
 * - Special state that OVERRIDES normal operational states (exam requirement).
 * - Can be activated from most states except critical ones.
 * - Uses Memento pattern concept to save and restore previous state.
 * - Allows maintenance work while temporarily suspending normal state rules.
 * 
 * PATTERN JUSTIFICATION:
 * - This implements a temporary override mechanism as required.
 * - Follows the State pattern while adding a "pause" capability.
 * - The context saves the previous state to restore after maintenance.
 * 
 * ALLOWED TRANSITIONS:
 * - MANUTENCAO -> [PREVIOUS_STATE] (returns to state before maintenance)
 * - MANUTENCAO -> DESLIGADA (if maintenance requires shutdown)
 */
public class EstadoManutencao implements EstadoUsina {
    
    @Override
    public boolean ligar(ContextoUsinaNuclear contexto) {
        System.out.println("WARNING: Plant is in maintenance mode.");
        System.out.println("         Cannot perform normal operations.");
        System.out.println("         Exit maintenance mode first.");
        return false;
    }
    
    @Override
    public boolean desligar(ContextoUsinaNuclear contexto) {
        System.out.println("Shutting down plant from maintenance mode...");
        System.out.println("Maintenance session ended.");
        contexto.setEstado(new EstadoDesligada());
        return true;
    }
    
    @Override
    public void verificarCondicoes(ContextoUsinaNuclear contexto) {
        // In maintenance mode, automatic transitions are suspended
        // Operators have manual control
        System.out.println("Maintenance mode: Automatic safety checks suspended.");
        System.out.println("                  Manual operator control active.");
        
        // Still monitor critical values but don't auto-transition
        DadosReator dados = contexto.getDadosReator();
        if (dados.getTemperatura() > 400) {
            System.out.println("WARNING: High temperature detected during maintenance: " + 
                             dados.getTemperatura() + "C");
        }
    }
    
    @Override
    public boolean ativarManutencao(ContextoUsinaNuclear contexto) {
        System.out.println("WARNING: Already in maintenance mode.");
        return false;
    }
    
    /**
     * Exits maintenance mode and returns to previous state
     * This implements the "override" behavior - maintenance temporarily
     * suspends normal operations but can restore them
     */
    public boolean sairManutencao(ContextoUsinaNuclear contexto) {
        EstadoUsina estadoAnterior = contexto.getEstadoAnterior();
        
        if (estadoAnterior == null) {
            System.out.println("No previous state found. Defaulting to DESLIGADA.");
            contexto.setEstado(new EstadoDesligada());
            return true;
        }
        
        System.out.println("Exiting maintenance mode...");
        System.out.println("Returning to previous state: " + estadoAnterior.getNomeEstado());
        contexto.setEstado(estadoAnterior);
        return true;
    }
    
    @Override
    public String getDescricaoEstado() {
        return "Plant is in MANUTENCAO mode. Normal operations suspended. Manual control active.";
    }
    
    @Override
    public String getNomeEstado() {
        return "MANUTENCAO";
    }
}

