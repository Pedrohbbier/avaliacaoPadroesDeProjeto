/**
 * QUESTION 3 - STATE PATTERN
 * 
 * State: DESLIGADA
 * 
 * DESIGN DECISION:
 * - Initial and safe state of the plant.
 * - From this state, only turning on or entering maintenance is possible.
 * - Implements safety validations before allowing startup.
 * 
 * ALLOWED TRANSITIONS:
 * - DESLIGADA -> OPERACAO_NORMAL (via ligar())
 * - DESLIGADA -> MANUTENCAO (via ativarManutencao())
 */
public class EstadoDesligada implements EstadoUsina {
    
    @Override
    public boolean ligar(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        // SAFETY VALIDATION: Cooling system must be active
        if (!dados.isSistemaResfriamentoAtivo()) {
            System.out.println("ERROR: Cannot turn on plant with inactive cooling system!");
            return false;
        }
        
        // SAFETY VALIDATION: Temperature must be low
        if (dados.getTemperatura() > 100) {
            System.out.println("ERROR: Temperature too high to turn on the plant!");
            return false;
        }
        
        // Transition allowed
        System.out.println("Turning on the plant...");
        contexto.setEstado(new EstadoOperacaoNormal());
        return true;
    }
    
    @Override
    public boolean desligar(ContextoUsinaNuclear contexto) {
        System.out.println("WARNING: Plant is already DESLIGADA.");
        return false;
    }
    
    @Override
    public void verificarCondicoes(ContextoUsinaNuclear contexto) {
        // In DESLIGADA state, there are no automatic checks
        // The plant is at rest
    }
    
    @Override
    public boolean ativarManutencao(ContextoUsinaNuclear contexto) {
        System.out.println("Activating maintenance mode...");
        contexto.salvarEstadoAnterior(this);
        contexto.setEstado(new EstadoManutencao());
        return true;
    }
    
    @Override
    public String getDescricaoEstado() {
        return "Plant is DESLIGADA. System at rest and safe.";
    }
    
    @Override
    public String getNomeEstado() {
        return "DESLIGADA";
    }
}
