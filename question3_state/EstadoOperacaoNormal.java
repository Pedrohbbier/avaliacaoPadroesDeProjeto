/**
 * QUESTION 3 - STATE PATTERN
 * 
 * State: OPERACAO_NORMAL
 * 
 * DESIGN DECISION:
 * - Standard operation state of the plant.
 * - Constantly monitors temperature to detect anomalies.
 * - Implements rule: OPERACAO_NORMAL -> ALERTA_AMARELO if temperature > 300C
 * 
 * ALLOWED TRANSITIONS:
 * - OPERACAO_NORMAL -> DESLIGADA (via desligar())
 * - OPERACAO_NORMAL -> ALERTA_AMARELO (automatic when temperature > 300C)
 * - OPERACAO_NORMAL -> MANUTENCAO (via ativarManutencao())
 * 
 * CIRCULAR TRANSITION PREVENTION:
 * - Does not allow returning to DESLIGADA if there are dangerous conditions
 */
public class EstadoOperacaoNormal implements EstadoUsina {
    
    @Override
    public boolean ligar(ContextoUsinaNuclear contexto) {
        System.out.println("WARNING: Plant is already in OPERACAO_NORMAL.");
        return false;
    }
    
    @Override
    public boolean desligar(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        // DANGEROUS TRANSITION PREVENTION:
        // Does not allow shutdown if temperature is too high
        if (dados.getTemperatura() > 250) {
            System.out.println("ERROR: Temperature too high to safely shut down the plant!");
            System.out.println("       Wait for cooling or activate emergency procedures.");
            return false;
        }
        
        // Safe transition allowed
        System.out.println("Safely shutting down the plant...");
        contexto.setEstado(new EstadoDesligada());
        return true;
    }
    
    @Override
    public void verificarCondicoes(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        // EXAM RULE: OPERACAO_NORMAL -> ALERTA_AMARELO if temperature > 300C
        if (dados.getTemperatura() > 300) {
            System.out.println("ALERT: Temperature exceeded 300C!");
            System.out.println("       Automatic transition: OPERACAO_NORMAL -> ALERTA_AMARELO");
            
            // Mark timestamp to control the 30 seconds
            dados.setTimestampAlertaAmarelo(System.currentTimeMillis());
            
            contexto.setEstado(new EstadoAlertaAmarelo());
        }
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
        return "Plant is in OPERACAO_NORMAL. All systems functioning properly.";
    }
    
    @Override
    public String getNomeEstado() {
        return "OPERACAO_NORMAL";
    }
}
