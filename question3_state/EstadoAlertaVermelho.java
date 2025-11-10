/**
 * QUESTION 3 - STATE PATTERN
 * 
 * State: ALERTA_VERMELHO
 * 
 * DESIGN DECISION:
 * - Critical state that precedes emergency.
 * - It is the ONLY state that can transition to EMERGENCIA (exam requirement).
 * - Implements rule: ALERTA_VERMELHO -> EMERGENCIA if cooling system fails
 * - This is a UNIDIRECTIONAL transition (cannot return from EMERGENCIA)
 * 
 * ALLOWED TRANSITIONS:
 * - ALERTA_VERMELHO -> EMERGENCIA (automatic if cooling system fails)
 * - ALERTA_VERMELHO -> ALERTA_AMARELO (if conditions improve)
 * - ALERTA_VERMELHO -> DESLIGADA (controlled emergency shutdown)
 * 
 * DANGEROUS CIRCULAR TRANSITION PREVENTION:
 * - Once in EMERGENCIA, there is no return (terminal state for this cycle)
 * - Shutdown is only allowed under very specific conditions
 */
public class EstadoAlertaVermelho implements EstadoUsina {
    
    @Override
    public boolean ligar(ContextoUsinaNuclear contexto) {
        System.out.println("WARNING: Plant is already on (in ALERTA_VERMELHO - CRITICAL!).");
        return false;
    }
    
    @Override
    public boolean desligar(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        // DANGEROUS TRANSITION PREVENTION:
        // Shutdown in ALERTA_VERMELHO is only allowed if cooling system is active
        if (!dados.isSistemaResfriamentoAtivo()) {
            System.out.println("CRITICAL ERROR: Cannot shut down with inactive cooling system!");
            System.out.println("                Risk of core meltdown. Declare EMERGENCIA!");
            return false;
        }
        
        if (dados.getTemperatura() > 400) {
            System.out.println("CRITICAL ERROR: Temperature too high for safe shutdown!");
            System.out.println("                Risk of explosion. Emergency procedures must be activated.");
            return false;
        }
        
        System.out.println("CONTROLLED EMERGENCY SHUTDOWN initiated...");
        System.out.println("All safety systems activated.");
        contexto.setEstado(new EstadoDesligada());
        return true;
    }
    
    @Override
    public void verificarCondicoes(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        // EXAM RULE: ALERTA_VERMELHO -> EMERGENCIA if cooling system fails
        if (!dados.isSistemaResfriamentoAtivo()) {
            System.out.println("CATASTROPHIC FAILURE: COOLING SYSTEM INACTIVE!");
            System.out.println("                      Automatic transition: ALERTA_VERMELHO -> EMERGENCIA");
            System.out.println("                      ATTENTION: This is the ONLY path to EMERGENCIA state!");
            
            contexto.setEstado(new EstadoEmergencia());
            return;
        }
        
        // Check if conditions improved
        if (dados.getTemperatura() <= 400 && dados.getTemperatura() > 300) {
            System.out.println("INFO: Temperature reduced to ALERTA_AMARELO level.");
            System.out.println("      Operator can downgrade alert state if appropriate.");
        } else if (dados.getTemperatura() > 450) {
            System.out.println("EXTREMELY CRITICAL TEMPERATURE: " + dados.getTemperatura() + "C");
            System.out.println("Imminent risk of cooling system failure!");
        }
    }
    
    @Override
    public boolean ativarManutencao(ContextoUsinaNuclear contexto) {
        // In ALERTA_VERMELHO, maintenance is not allowed
        // Must stabilize situation first
        System.out.println("ERROR: Cannot enter maintenance during ALERTA_VERMELHO!");
        System.out.println("       First stabilize the situation or declare EMERGENCIA.");
        return false;
    }
    
    @Override
    public String getDescricaoEstado() {
        return "Plant is in ALERTA_VERMELHO! CRITICAL situation. Imminent risk of emergency.";
    }
    
    @Override
    public String getNomeEstado() {
        return "ALERTA_VERMELHO";
    }
    
    /**
     * Specific method to downgrade to ALERTA_AMARELO
     * Requires rigorous validation
     */
    public boolean rebaixarParaAlertaAmarelo(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        if (dados.getTemperatura() <= 400 && dados.isSistemaResfriamentoAtivo()) {
            System.out.println("Conditions improved. Downgrading to ALERTA_AMARELO.");
            contexto.setEstado(new EstadoAlertaAmarelo());
            return true;
        } else {
            System.out.println("ERROR: Conditions still critical. Downgrade denied.");
            return false;
        }
    }
}
