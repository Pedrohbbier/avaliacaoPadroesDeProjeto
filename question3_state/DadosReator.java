/**
 * QUESTION 3 - STATE PATTERN
 * 
 * Class that encapsulates nuclear reactor data.
 * 
 * DESIGN DECISION:
 * - We use a separate object to store reactor data following the
 *   SRP (Single Responsibility Principle) from SOLID.
 * - This class is responsible ONLY for storing and validating reactor data.
 * - Facilitates maintenance and allows expanding data without modifying state logic.
 */
public class DadosReator {
    private double temperatura;      // in Celsius
    private double pressao;          // in bar
    private double nivelRadiacao;    // in mSv/h
    private boolean sistemaResfriamentoAtivo;
    private long timestampAlertaAmarelo;  // to control the 30 seconds
    
    /**
     * Default constructor - initializes with safe values
     */
    public DadosReator() {
        this.temperatura = 20.0;
        this.pressao = 1.0;
        this.nivelRadiacao = 0.1;
        this.sistemaResfriamentoAtivo = true;
        this.timestampAlertaAmarelo = 0;
    }
    
    // Getters and Setters
    public double getTemperatura() {
        return temperatura;
    }
    
    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }
    
    public double getPressao() {
        return pressao;
    }
    
    public void setPressao(double pressao) {
        this.pressao = pressao;
    }
    
    public double getNivelRadiacao() {
        return nivelRadiacao;
    }
    
    public void setNivelRadiacao(double nivelRadiacao) {
        this.nivelRadiacao = nivelRadiacao;
    }
    
    public boolean isSistemaResfriamentoAtivo() {
        return sistemaResfriamentoAtivo;
    }
    
    public void setSistemaResfriamentoAtivo(boolean sistemaResfriamentoAtivo) {
        this.sistemaResfriamentoAtivo = sistemaResfriamentoAtivo;
    }
    
    public long getTimestampAlertaAmarelo() {
        return timestampAlertaAmarelo;
    }
    
    public void setTimestampAlertaAmarelo(long timestampAlertaAmarelo) {
        this.timestampAlertaAmarelo = timestampAlertaAmarelo;
    }
    
    /**
     * Returns the time in seconds since yellow alert was activated
     */
    public long getTempoDesdeAlertaAmarelo() {
        if (timestampAlertaAmarelo == 0) {
            return 0;
        }
        return (System.currentTimeMillis() - timestampAlertaAmarelo) / 1000;
    }
    
    @Override
    public String toString() {
        return String.format(
            "Temperature: %.1fC | Pressure: %.1f bar | Radiation: %.2f mSv/h | Cooling: %s",
            temperatura, pressao, nivelRadiacao, 
            sistemaResfriamentoAtivo ? "ACTIVE" : "FAILED"
        );
    }
}
