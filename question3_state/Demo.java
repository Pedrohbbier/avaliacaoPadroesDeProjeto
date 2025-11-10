/**
 * QUESTION 3 - STATE PATTERN
 * 
 * Demonstration class for the nuclear plant control system.
 * 
 * This demo shows:
 * 1. All required state transitions as per exam specification
 * 2. Validation of complex conditions (temperature, pressure, radiation)
 * 3. Bidirectional vs unidirectional transitions
 * 4. Prevention of dangerous circular transitions
 * 5. EMERGENCIA only accessible via ALERTA_VERMELHO
 * 6. MANUTENCAO mode that overrides normal states temporarily
 */
public class Demo {
    
    public static void main(String[] args) {
        System.out.println("NUCLEAR PLANT CONTROL SYSTEM - STATE PATTERN DEMO");
        System.out.println("Question 3 - Design Patterns Evaluation\n");
        
        ContextoUsinaNuclear usina = new ContextoUsinaNuclear();
        DadosReator dados = usina.getDadosReator();
        
        // SCENARIO 1: Normal startup and operation
        System.out.println("\n### SCENARIO 1: Normal Startup ###");
        usina.imprimirStatus();
        
        System.out.println("Attempting to turn on plant...");
        usina.ligar();
        usina.imprimirStatus();
        
        // SCENARIO 2: Temperature rise - OPERACAO_NORMAL -> ALERTA_AMARELO
        System.out.println("\n### SCENARIO 2: Temperature Rise (Rule 1) ###");
        System.out.println("Simulating temperature increase to 310C...");
        dados.setTemperatura(310);
        usina.verificarCondicoes();
        usina.imprimirStatus();
        
        // SCENARIO 3: Temperature continues to rise - ALERTA_AMARELO -> ALERTA_VERMELHO
        System.out.println("\n### SCENARIO 3: Critical Temperature (Rule 2) ###");
        System.out.println("Simulating temperature increase to 420C...");
        dados.setTemperatura(420);
        
        System.out.println("\nWaiting 5 seconds...");
        try { Thread.sleep(5000); } catch (InterruptedException e) {}
        
        System.out.println("Checking conditions after 5 seconds (need 30s for transition)...");
        usina.verificarCondicoes();
        
        System.out.println("\nSimulating additional 26 seconds passed (total 31s)...");
        // Adjust timestamp to simulate 31 seconds elapsed
        dados.setTimestampAlertaAmarelo(System.currentTimeMillis() - 31000);
        usina.verificarCondicoes();
        usina.imprimirStatus();
        
        // SCENARIO 4: Cooling system failure - ALERTA_VERMELHO -> EMERGENCIA
        System.out.println("\n### SCENARIO 4: Cooling System Failure (Rule 3) ###");
        System.out.println("Simulating cooling system failure...");
        dados.setSistemaResfriamentoAtivo(false);
        usina.verificarCondicoes();
        usina.imprimirStatus();
        
        // SCENARIO 5: Demonstrating that EMERGENCIA can only come from ALERTA_VERMELHO
        System.out.println("\n### SCENARIO 5: Testing EMERGENCIA Access Path ###");
        System.out.println("Creating new plant instance to test...");
        ContextoUsinaNuclear usina2 = new ContextoUsinaNuclear();
        DadosReator dados2 = usina2.getDadosReator();
        
        usina2.ligar();
        System.out.println("\nCurrent state: " + usina2.getNomeEstado());
        System.out.println("Simulating direct cooling failure from OPERACAO_NORMAL...");
        dados2.setSistemaResfriamentoAtivo(false);
        dados2.setTemperatura(420);
        usina2.verificarCondicoes();
        System.out.println("Notice: No transition to EMERGENCIA from OPERACAO_NORMAL!");
        System.out.println("Current state: " + usina2.getNomeEstado());
        
        // SCENARIO 6: Maintenance mode override
        System.out.println("\n### SCENARIO 6: Maintenance Mode Override ###");
        ContextoUsinaNuclear usina3 = new ContextoUsinaNuclear();
        usina3.ligar();
        System.out.println("Plant in " + usina3.getNomeEstado());
        
        System.out.println("\nActivating maintenance mode (overrides current state)...");
        usina3.ativarManutencao();
        usina3.imprimirStatus();
        
        System.out.println("Attempting to turn on during maintenance...");
        usina3.ligar();  // Should be blocked
        
        System.out.println("\nExiting maintenance mode (restores previous state)...");
        usina3.sairManutencao();
        usina3.imprimirStatus();
        
        // SCENARIO 7: Preventing dangerous circular transitions
        System.out.println("\n### SCENARIO 7: Circular Transition Prevention ###");
        ContextoUsinaNuclear usina4 = new ContextoUsinaNuclear();
        usina4.ligar();
        DadosReator dados4 = usina4.getDadosReator();
        
        dados4.setTemperatura(350);
        System.out.println("Temperature at 350C. Attempting to shut down...");
        usina4.desligar();  // Should be blocked
        System.out.println("Shutdown prevented! Current state: " + usina4.getNomeEstado());
        
        // SCENARIO 8: Safe shutdown path
        System.out.println("\n### SCENARIO 8: Safe Shutdown ###");
        dados4.setTemperatura(200);
        System.out.println("Temperature reduced to 200C. Attempting shutdown...");
        usina4.desligar();
        usina4.imprimirStatus();
        
        // SCENARIO 9: Testing all transitions
        System.out.println("\n### SCENARIO 9: Complete Transition Chain ###");
        System.out.println("Demonstrating: DESLIGADA -> OPERACAO_NORMAL -> ALERTA_AMARELO -> ALERTA_VERMELHO -> EMERGENCIA");
        
        ContextoUsinaNuclear usina5 = new ContextoUsinaNuclear();
        DadosReator dados5 = usina5.getDadosReator();
        
        System.out.println("\n1. Starting from: " + usina5.getNomeEstado());
        
        usina5.ligar();
        System.out.println("2. After ligar(): " + usina5.getNomeEstado());
        
        dados5.setTemperatura(320);
        usina5.verificarCondicoes();
        System.out.println("3. After temp 320C: " + usina5.getNomeEstado());
        
        dados5.setTemperatura(410);
        dados5.setTimestampAlertaAmarelo(System.currentTimeMillis() - 35000);
        usina5.verificarCondicoes();
        System.out.println("4. After temp 410C for 35s: " + usina5.getNomeEstado());
        
        dados5.setSistemaResfriamentoAtivo(false);
        usina5.verificarCondicoes();
        System.out.println("5. After cooling failure: " + usina5.getNomeEstado());
    }
}

