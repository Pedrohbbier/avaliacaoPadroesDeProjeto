import java.util.HashMap;
import java.util.UUID;

/**
 * QUESTÃO 2: ADAPTER PATTERN - Legacy Banking Integration
 *
 * DESIGN DECISION: Sistema Legado (Adaptee)
 *
 * Este representa o sistema bancário legado antigo que não podemos modificar.
 * Possui uma interface complexa baseada em HashMap com nomes de parâmetros obscuros.
 *
 * CARACTERÍSTICAS PRINCIPAIS:
 * - Usa HashMap<String, Object> para parâmetros (não tipado)
 * - Requer nomes de campos específicos e codificação
 * - Usa códigos numéricos para moedas (USD=1, EUR=2, BRL=3)
 * - Possui campos obrigatórios que não existem na interface moderna
 *
 * POR QUE PRECISAMOS DE UM ADAPTER:
 * - Interface incompatível com sistemas modernos
 * - Não podemos modificar este código legado (comum em empresas)
 * - Precisamos fazer a ponte entre o antigo e o novo
 */
public class SistemaBancarioLegado {

    /**
     * Método legado para processamento de transações.
     * Usa HashMap não tipado com nomes de chaves específicos.
     *
     * PARÂMETROS OBRIGATÓRIOS:
     * - "numeroCartao" (String): Número do cartão
     * - "valor" (Double): Valor da transação
     * - "codigoMoeda" (Integer): Código da moeda (1=USD, 2=EUR, 3=BRL)
     * - "codigoOperacao" (String): Código da operação (obrigatório no legado, não existe no moderno)
     * - "codigoEstabelecimento" (String): Código do estabelecimento (obrigatório no legado)
     *
     * RETORNA HashMap com:
     * - "aprovado" (Boolean): Se foi aprovado
     * - "codigoAutorizacao" (String): Código de autorização
     * - "mensagemRetorno" (String): Mensagem de retorno
     */
    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        System.out.println("\n[SISTEMA LEGADO] Processando transacao com parametros:");

        // Validar campos obrigatórios do legado
        validarParametrosLegado(parametros);

        // Extrair parâmetros (modo legado - não tipado, propenso a erros)
        String numeroCartao = (String) parametros.get("numeroCartao");
        Double valor = (Double) parametros.get("valor");
        Integer codigoMoeda = (Integer) parametros.get("codigoMoeda");
        String codigoOperacao = (String) parametros.get("codigoOperacao");
        String codigoEstabelecimento = (String) parametros.get("codigoEstabelecimento");

        System.out.println("  - numeroCartao: " + numeroCartao);
        System.out.println("  - valor: " + valor);
        System.out.println("  - codigoMoeda: " + codigoMoeda + " (" + decodificarMoeda(codigoMoeda) + ")");
        System.out.println("  - codigoOperacao: " + codigoOperacao);
        System.out.println("  - codigoEstabelecimento: " + codigoEstabelecimento);

        // Lógica de processamento dummy
        boolean aprovado = valor < 10000.0; // Aprovar se valor < 10000
        String codigoAutorizacao = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String mensagemRetorno = aprovado ?
            "TRANSACAO APROVADA PELO SISTEMA LEGADO" :
            "TRANSACAO NEGADA - LIMITE EXCEDIDO";

        // Construir resposta legada
        HashMap<String, Object> resposta = new HashMap<>();
        resposta.put("aprovado", aprovado);
        resposta.put("codigoAutorizacao", codigoAutorizacao);
        resposta.put("mensagemRetorno", mensagemRetorno);
        resposta.put("valorProcessado", valor);
        resposta.put("codigoMoeda", codigoMoeda);

        System.out.println("[SISTEMA LEGADO] Resposta: " + mensagemRetorno);

        return resposta;
    }

    private void validarParametrosLegado(HashMap<String, Object> parametros) {
        if (!parametros.containsKey("numeroCartao")) {
            throw new IllegalArgumentException("Campo obrigatorio ausente: numeroCartao");
        }
        if (!parametros.containsKey("valor")) {
            throw new IllegalArgumentException("Campo obrigatorio ausente: valor");
        }
        if (!parametros.containsKey("codigoMoeda")) {
            throw new IllegalArgumentException("Campo obrigatorio ausente: codigoMoeda");
        }
        if (!parametros.containsKey("codigoOperacao")) {
            throw new IllegalArgumentException("Campo obrigatorio ausente: codigoOperacao");
        }
        if (!parametros.containsKey("codigoEstabelecimento")) {
            throw new IllegalArgumentException("Campo obrigatorio ausente: codigoEstabelecimento");
        }
    }

    private String decodificarMoeda(int codigo) {
        switch (codigo) {
            case 1: return "USD";
            case 2: return "EUR";
            case 3: return "BRL";
            default: return "DESCONHECIDO";
        }
    }
}
