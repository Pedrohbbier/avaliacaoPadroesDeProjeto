/**
 * QUESTÃO 2: ADAPTER PATTERN - Legacy Banking Integration
 *
 * CLASSE DE DEMONSTRAÇÃO
 *
 * Esta demo mostra:
 * 1. Código moderno chamando sistema legado através do adapter
 * 2. Conversão bidirecional (moderno -> legado -> moderno)
 * 3. Codificação de moedas (USD=1, EUR=2, BRL=3)
 * 4. Tratamento de campos obrigatórios do legado não presentes na interface moderna
 * 5. Interface moderna type-safe vs HashMap legado não tipado
 *
 * VALIDAÇÃO DE REQUISITOS:
 * - Converte interface moderna para formato legado
 * - Legado usa HashMap<String, Object>
 * - Conversão bidirecional (requisições e respostas)
 * - Trata campos obrigatórios do legado (codigoOperacao, codigoEstabelecimento)
 * - Codificação de moedas: USD=1, EUR=2, BRL=3
 */
public class Demo {
    public static void main(String[] args) {
        System.out.println("--------------------------------------------------------------");
        System.out.println("QUESTAO 2: ADAPTER PATTERN - SISTEMA BANCARIO LEGADO");
        System.out.println("--------------------------------------------------------------");

        // Criar sistema legado (não pode ser modificado)
        SistemaBancarioLegado sistemaLegado = new SistemaBancarioLegado();

        // Criar adapter para fazer sistema legado funcionar com interface moderna
        AdaptadorSistemaBancario adapter = new AdaptadorSistemaBancario(sistemaLegado);

        // Configurar campos obrigatórios do legado que não existem na interface moderna
        adapter.setCodigoOperacaoPadrao("COMPRA_ONLINE");
        adapter.setCodigoEstabelecimentoPadrao("ESTAB_ECOMMERCE_789");

        System.out.println("\nAdapter configurado com campos obrigatorios do legado:");
        System.out.println("(Estes campos sao obrigatorios no legado mas nao existem na interface moderna)");

        // Cenário 1: Transação em USD
        System.out.println("\n--------------------------------------------------------------");
        System.out.println("CENARIO 1: Transacao em USD (Codigo: 1)");
        System.out.println("--------------------------------------------------------------");

        RespostaTransacao resposta1 = adapter.autorizar(
            "4532-1111-2222-3333",
            1500.00,
            "USD"
        );

        System.out.println("\nResposta Moderna Recebida:");
        System.out.println(resposta1);

        // Cenário 2: Transação em EUR
        System.out.println("\n--------------------------------------------------------------");
        System.out.println("CENARIO 2: Transacao em EUR (Codigo: 2)");
        System.out.println("--------------------------------------------------------------");

        RespostaTransacao resposta2 = adapter.autorizar(
            "5555-4444-3333-2222",
            2500.00,
            "EUR"
        );

        System.out.println("\nResposta Moderna Recebida:");
        System.out.println(resposta2);

        // Cenário 3: Transação em BRL
        System.out.println("\n--------------------------------------------------------------");
        System.out.println("CENARIO 3: Transacao em BRL (Codigo: 3)");
        System.out.println("--------------------------------------------------------------");

        RespostaTransacao resposta3 = adapter.autorizar(
            "6011-8888-9999-0000",
            5000.00,
            "BRL"
        );

        System.out.println("\nResposta Moderna Recebida:");
        System.out.println(resposta3);

        // Cenário 4: Transação grande (deve ser negada)
        System.out.println("\n--------------------------------------------------------------");
        System.out.println("CENARIO 4: Transacao Grande - Testando Recusa");
        System.out.println("--------------------------------------------------------------");

        RespostaTransacao resposta4 = adapter.autorizar(
            "3782-111111-11111",
            15000.00,
            "USD"
        );

        System.out.println("\nResposta Moderna Recebida:");
        System.out.println(resposta4);

        // Cenário 5: Demonstrar tratamento de erros com moeda não suportada
        System.out.println("\n--------------------------------------------------------------");
        System.out.println("CENARIO 5: Tratamento de Erros - Moeda Nao Suportada");
        System.out.println("--------------------------------------------------------------");

        try {
            adapter.autorizar("1234-5678-9012-3456", 1000.00, "JPY");
        } catch (IllegalArgumentException e) {
            System.out.println("\nErro Esperado Capturado:");
            System.out.println("   " + e.getMessage());
            System.out.println("   Adapter valida codigos de moeda corretamente!");
        }

        // Resumo
        System.out.println("\n--------------------------------------------------------------");
        System.out.println("RESUMO DA DEMONSTRACAO");
        System.out.println("--------------------------------------------------------------");
        System.out.println("- Codigo moderno chama sistema legado com sucesso via adapter");
        System.out.println("- Conversao bidirecional funcionando (moderno <-> legado)");
        System.out.println("- Codificacao de moedas implementada (USD=1, EUR=2, BRL=3)");
        System.out.println("- Campos obrigatorios do legado tratados automaticamente:");
        System.out.println("    - codigoOperacao (nao existe na interface moderna)");
        System.out.println("    - codigoEstabelecimento (nao existe na interface moderna)");
        System.out.println("- Type safety: Interface moderna usa tipos fortes");
        System.out.println("- Legado intocado: Sem modificacoes no codigo legado");
        System.out.println("\nPRINCIPIOS SOLID VALIDADOS:");
        System.out.println("- SRP: Adapter tem responsabilidade unica de conversao");
        System.out.println("- OCP: Pode estender com novas moedas sem modificar legado");
        System.out.println("- ISP: Interfaces limpas e focadas");
        System.out.println("- DIP: Cliente depende da abstracao ProcessadorTransacoes");
        System.out.println("--------------------------------------------------------------");
    }
}
