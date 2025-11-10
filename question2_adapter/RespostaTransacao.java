/**
 * QUESTÃO 2: ADAPTER PATTERN - Legacy Banking Integration
 *
 * DESIGN DECISION: Objeto de Resposta Moderno
 *
 * Resposta moderna e limpa com campos claros.
 * Fornece acesso type-safe aos resultados da transação.
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Responsabilidade única de armazenar dados de resposta de transação
 */
public class RespostaTransacao {
    private boolean aprovado;
    private String idTransacao;
    private String mensagem;
    private double valorProcessado;
    private String moeda;

    public RespostaTransacao(boolean aprovado, String idTransacao,
                            String mensagem, double valorProcessado, String moeda) {
        this.aprovado = aprovado;
        this.idTransacao = idTransacao;
        this.mensagem = mensagem;
        this.valorProcessado = valorProcessado;
        this.moeda = moeda;
    }

    public boolean isAprovado() { return aprovado; }
    public String getIdTransacao() { return idTransacao; }
    public String getMensagem() { return mensagem; }
    public double getValorProcessado() { return valorProcessado; }
    public String getMoeda() { return moeda; }

    @Override
    public String toString() {
        return String.format(
            "RespostaTransacao[aprovado=%s, id=%s, valor=%.2f %s, mensagem=%s]",
            aprovado, idTransacao, valorProcessado, moeda, mensagem
        );
    }
}
