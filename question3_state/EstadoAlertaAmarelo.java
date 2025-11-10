/**
 * QUESTION 3 - STATE PATTERN
 * 
 * State: ALERTA_AMARELO
 * 
 * DESIGN DECISION:
 * - First alert level. Indicates something abnormal is happening.
 * - Monitors temperature and time to decide if escalates to ALERTA_VERMELHO.
 * - Implements rule: ALERTA_AMARELO -> ALERTA_VERMELHO if temperature > 400C for more than 30 seconds
 * - This transition is UNIDIRECTIONAL PROGRESSIVE (does not return to OPERACAO_NORMAL automatically)
 * 
 * ALLOWED TRANSITIONS:
 * - ALERTA_AMARELO -> ALERTA_VERMELHO (automatic if temperature > 400C for 30s)
 * - ALERTA_AMARELO -> OPERACAO_NORMAL (manual, if conditions improve)
 * - ALERTA_AMARELO -> MANUTENCAO (via ativarManutencao())
 * 
 * DECISION: Transition to OPERACAO_NORMAL is only allowed manually
 * via specific method, not automatically, to ensure an operator
 * validates that the situation is truly under control.
 */
public class EstadoAlertaAmarelo implements EstadoUsina {
    
    @Override
    public boolean ligar(ContextoUsinaNuclear contexto) {
        System.out.println("WARNING: Plant is already on (in ALERTA_AMARELO).");
        return false;
    }
    
    @Override
    public boolean desligar(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        // DANGEROUS TRANSITION PREVENTION:
        // In alert state, shutting down can be dangerous
        if (dados.getTemperatura() > 350) {
            System.out.println("ERROR: Temperature too high! Shutdown can be dangerous.");
            System.out.println("       Recommended to reduce temperature first.");
            return false;
        }
        
        System.out.println("Shutting down plant in alert mode...");
        // Reset timestamp
        dados.setTimestampAlertaAmarelo(0);
        contexto.setEstado(new EstadoDesligada());
        return true;
    }
    
    @Override
    public void verificarCondicoes(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        // EXAM RULE: ALERTA_AMARELO -> ALERTA_VERMELHO 
        // if temperature > 400C for more than 30 seconds
        if (dados.getTemperatura() > 400) {
            long tempoDecorrido = dados.getTempoDesdeAlertaAmarelo();
            
            System.out.println(String.format(
                "CRITICAL: Temperature at %.1fC (above 400C) for %d seconds",
                dados.getTemperatura(), tempoDecorrido
            ));
            
            if (tempoDecorrido > 30) {
                System.out.println("CRITICAL ALERT: Temperature above 400C for more than 30 seconds!");
                System.out.println("                Automatic transition: ALERTA_AMARELO -> ALERTA_VERMELHO");
                
                contexto.setEstado(new EstadoAlertaVermelho());
            } else {
                System.out.println(String.format(
                    "                Escalation to ALERTA_VERMELHO in %d seconds if no improvement.",
                    30 - tempoDecorrido
                ));
            }
        } else if (dados.getTemperatura() <= 300) {
            // Temperature returned to normal, but requires manual operator action
            System.out.println("INFO: Temperature normalized. Operator can return to OPERACAO_NORMAL.");
        }
    }
    
    @Override
    public boolean ativarManutencao(ContextoUsinaNuclear contexto) {
        System.out.println("Activating maintenance mode from ALERTA_AMARELO...");
        contexto.salvarEstadoAnterior(this);
        contexto.setEstado(new EstadoManutencao());
        return true;
    }
    
    @Override
    public String getDescricaoEstado() {
        return "Plant is in ALERTA_AMARELO. Elevated temperature detected. Intensive monitoring active.";
    }
    
    @Override
    public String getNomeEstado() {
        return "ALERTA_AMARELO";
    }
    
    /**
     * Specific method to manually return to normal operation
     * Requires operator validation
     */
    public boolean retornarOperacaoNormal(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        if (dados.getTemperatura() <= 300 && dados.isSistemaResfriamentoAtivo()) {
            System.out.println("Conditions normalized. Returning to OPERACAO_NORMAL.");
            dados.setTimestampAlertaAmarelo(0);
            contexto.setEstado(new EstadoOperacaoNormal());
            return true;
        } else {
            System.out.println("ERROR: Conditions are still not safe for normal operation.");
            return false;
        }
    }
}
