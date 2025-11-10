/**
 * QUESTION 3 - STATE PATTERN
 * 
 * State: EMERGENCIA
 * 
 * DESIGN DECISION:
 * - Terminal state representing catastrophic failure.
 * - Can ONLY be reached from ALERTA_VERMELHO (exam requirement).
 * - This prevents dangerous circular transitions and ensures proper escalation.
 * - Once in this state, only emergency shutdown or maintenance is possible.
 * 
 * ALLOWED TRANSITIONS:
 * - EMERGENCIA -> DESLIGADA (emergency shutdown, if safe)
 * - EMERGENCIA -> MANUTENCAO (for emergency repairs)
 * 
 * CIRCULAR TRANSITION PREVENTION:
 * - Cannot return to normal operation states without going through maintenance
 * - This is a TERMINAL state in the normal operational flow
 * - Represents the end of the escalation chain: OPERACAO_NORMAL -> ALERTA_AMARELO -> ALERTA_VERMELHO -> EMERGENCIA
 */
public class EstadoEmergencia implements EstadoUsina {
    
    @Override
    public boolean ligar(ContextoUsinaNuclear contexto) {
        System.out.println("CRITICAL ERROR: Plant is in EMERGENCIA state!");
        System.out.println("                Cannot perform normal startup.");
        return false;
    }
    
    @Override
    public boolean desligar(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        // Emergency shutdown is always critical
        System.out.println("EMERGENCY SHUTDOWN PROTOCOL ACTIVATED");
        System.out.println("WARNING: Shutdown under emergency conditions is high risk.");
        
        // Even in emergency, some safety checks
        if (dados.getTemperatura() > 500) {
            System.out.println("CRITICAL: Temperature extremely high (" + dados.getTemperatura() + "C).");
            System.out.println("          Core meltdown may be in progress.");
            System.out.println("          Activating all containment protocols...");
        }
        
        System.out.println("Emergency shutdown complete. Plant is DESLIGADA.");
        System.out.println("ATTENTION: Full inspection and maintenance required before restart.");
        
        contexto.setEstado(new EstadoDesligada());
        return true;
    }
    
    @Override
    public void verificarCondicoes(ContextoUsinaNuclear contexto) {
        DadosReator dados = contexto.getDadosReator();
        
        // In EMERGENCIA, constantly report critical conditions
        System.out.println("EMERGENCY STATE ACTIVE - Critical monitoring:");
        System.out.println("  Temperature: " + dados.getTemperatura() + "C");
        System.out.println("  Pressure: " + dados.getPressao() + " bar");
        System.out.println("  Radiation: " + dados.getNivelRadiacao() + " mSv/h");
        System.out.println("  Cooling system: " + (dados.isSistemaResfriamentoAtivo() ? "ACTIVE" : "FAILED"));
        
        if (dados.getTemperatura() > 600) {
            System.out.println("CATASTROPHIC: Temperature above 600C!");
            System.out.println("               Containment breach possible.");
            System.out.println("               Evacuate all personnel immediately!");
        }
        
        if (dados.getNivelRadiacao() > 100) {
            System.out.println("CATASTROPHIC: Radiation levels extremely high!");
            System.out.println("               Possible containment failure.");
        }
    }
    
    @Override
    public boolean ativarManutencao(ContextoUsinaNuclear contexto) {
        System.out.println("Activating EMERGENCY MAINTENANCE mode...");
        System.out.println("WARNING: Emergency repairs are extremely dangerous.");
        System.out.println("         All safety protocols must be followed.");
        
        contexto.salvarEstadoAnterior(this);
        contexto.setEstado(new EstadoManutencao());
        return true;
    }
    
    @Override
    public String getDescricaoEstado() {
        return "Plant is in EMERGENCIA! CATASTROPHIC FAILURE. Immediate action required.";
    }
    
    @Override
    public String getNomeEstado() {
        return "EMERGENCIA";
    }
}

