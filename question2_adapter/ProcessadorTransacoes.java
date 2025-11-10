/**
 * QUESTÃO 2: ADAPTER PATTERN - Legacy Banking Integration
 *
 * DESIGN DECISION: Interface Moderna
 *
 * Esta é a interface moderna e limpa que os novos sistemas usam para processamento de transações.
 * Possui uma API simples e intuitiva com parâmetros fortemente tipados.
 *
 * SOLID PRINCIPLES APPLIED:
 * - ISP (Interface Segregation): Interface focada com método único e claro
 * - SRP: Responsabilidade única de definir o contrato de processamento de transações
 */
public interface ProcessadorTransacoes {
    /**
     * Autoriza uma transação com parâmetros modernos e limpos.
     *
     * @param cartao Número do cartão para a transação
     * @param valor Valor da transação
     * @param moeda Código da moeda (USD, EUR, BRL, etc.)
     * @return RespostaTransacao com resultado da autorização
     */
    RespostaTransacao autorizar(String cartao, double valor, String moeda);
}
