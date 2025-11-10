import java.util.HashMap;

/**
 * QUESTÃO 2: ADAPTER PATTERN - Legacy Banking Integration
 *
 * DESIGN DECISION: Adapter Bidirecional
 *
 * Este adapter torna o sistema legado compatível com a interface moderna.
 * É um adapter BIDIRECIONAL que converte em ambas direções:
 * 1. Moderno → Legado (para requisições)
 * 2. Legado → Moderno (para respostas)
 *
 * JUSTIFICATIVA DO PADRÃO - POR QUE ADAPTER PATTERN:
 * 1. Precisa integrar interfaces incompatíveis (requisito)
 * 2. Não pode modificar o sistema legado (restrição comum)
 * 3. Quer usar interface moderna e limpa no código novo
 * 4. Precisa de conversão bidirecional (requisito)
 *
 * RESPONSABILIDADES PRINCIPAIS:
 * - Converter chamadas de métodos modernos para formato HashMap legado
 * - Codificar moedas (USD=1, EUR=2, BRL=3) - REQUISITO
 * - Tratar campos obrigatórios do legado não presentes na interface moderna - REQUISITO
 * - Converter respostas legadas de volta para formato moderno - REQUISITO
 *
 * SOLID PRINCIPLES APPLIED:
 * - SRP: Responsabilidade única de adaptar interfaces
 * - OCP: Pode estender com novos códigos de moeda sem modificar sistema legado
 * - DIP: Depende da abstração ProcessadorTransacoes
 * - ISP: Implementa apenas a interface necessária para clientes
 */
public class AdaptadorSistemaBancario implements ProcessadorTransacoes {

    private SistemaBancarioLegado sistemaLegado;

    // Valores padrão para campos obrigatórios do legado que não existem na interface moderna
    private String codigoOperacaoPadrao = "COMPRA";
    private String codigoEstabelecimentoPadrao = "ESTAB_001";

    public AdaptadorSistemaBancario(SistemaBancarioLegado sistemaLegado) {
        this.sistemaLegado = sistemaLegado;
    }

    /**
     * Permite configurar valores padrão para campos obrigatórios do legado.
     * Isto trata o requisito: "campos obrigatórios do legado que não existem na interface moderna"
     */
    public void setCodigoOperacaoPadrao(String codigoOperacao) {
        this.codigoOperacaoPadrao = codigoOperacao;
    }

    public void setCodigoEstabelecimentoPadrao(String codigoEstabelecimento) {
        this.codigoEstabelecimentoPadrao = codigoEstabelecimento;
    }

    /**
     * MÉTODO DO ADAPTER: Moderno → Legado → Moderno
     *
     * Este método:
     * 1. Recebe parâmetros modernos (String, double, String)
     * 2. Converte para formato legado (HashMap com valores codificados)
     * 3. Chama sistema legado
     * 4. Converte resposta legada de volta para formato moderno
     *
     * Isto demonstra adaptação BIDIRECIONAL (requisito)
     */
    @Override
    public RespostaTransacao autorizar(String cartao, double valor, String moeda) {
        System.out.println("\n[ADAPTER] Convertendo chamada moderna para formato legado...");

        // PASSO 1: Converter parâmetros modernos para formato legado
        HashMap<String, Object> parametrosLegado = converterParaFormatoLegado(
            cartao, valor, moeda
        );

        // PASSO 2: Chamar sistema legado
        HashMap<String, Object> respostaLegada = sistemaLegado.processarTransacao(parametrosLegado);

        // PASSO 3: Converter resposta legada de volta para formato moderno (BIDIRECIONAL)
        System.out.println("[ADAPTER] Convertendo resposta legada para formato moderno...");
        RespostaTransacao respostaModerna = converterParaFormatoModerno(respostaLegada);

        return respostaModerna;
    }

    /**
     * CONVERSÃO: Moderno → Legado (Primeira direção)
     *
     * Trata:
     * - Codificação de moedas (USD=1, EUR=2, BRL=3) - REQUISITO
     * - Adicionar campos obrigatórios do legado - REQUISITO
     * - Conversão de tipos (double → Double, String → chaves apropriadas)
     */
    private HashMap<String, Object> converterParaFormatoLegado(
            String cartao, double valor, String moeda) {

        HashMap<String, Object> parametros = new HashMap<>();

        // Mapear parâmetros modernos para chaves legadas
        parametros.put("numeroCartao", cartao);
        parametros.put("valor", valor);

        // REQUISITO: Codificação de moedas
        parametros.put("codigoMoeda", codificarMoeda(moeda));

        // REQUISITO: Tratar campos obrigatórios do legado não presentes na interface moderna
        // Estes campos não existem no método autorizar() moderno,
        // então usamos valores padrão
        parametros.put("codigoOperacao", codigoOperacaoPadrao);
        parametros.put("codigoEstabelecimento", codigoEstabelecimentoPadrao);

        System.out.println("[ADAPTER] Moeda '" + moeda + "' mapeada para codigo: " +
                          codificarMoeda(moeda));
        System.out.println("[ADAPTER] Campos obrigatorios do legado adicionados:");
        System.out.println("  - codigoOperacao: " + codigoOperacaoPadrao);
        System.out.println("  - codigoEstabelecimento: " + codigoEstabelecimentoPadrao);

        return parametros;
    }

    /**
     * CONVERSÃO: Legado → Moderno (Segunda direção - BIDIRECIONAL)
     *
     * Converte HashMap não tipado de resposta para objeto moderno fortemente tipado.
     */
    private RespostaTransacao converterParaFormatoModerno(HashMap<String, Object> respostaLegada) {
        // Extrair do HashMap não tipado (formato legado)
        Boolean aprovado = (Boolean) respostaLegada.get("aprovado");
        String codigoAutorizacao = (String) respostaLegada.get("codigoAutorizacao");
        String mensagemRetorno = (String) respostaLegada.get("mensagemRetorno");
        Double valorProcessado = (Double) respostaLegada.get("valorProcessado");
        Integer codigoMoeda = (Integer) respostaLegada.get("codigoMoeda");

        // Decodificar moeda de volta para string
        String moeda = decodificarMoeda(codigoMoeda);

        // Criar resposta moderna, type-safe
        return new RespostaTransacao(
            aprovado,
            codigoAutorizacao,
            mensagemRetorno,
            valorProcessado,
            moeda
        );
    }

    /**
     * CODIFICAÇÃO DE MOEDAS: String moderna → Código numérico legado
     * REQUISITO: USD=1, EUR=2, BRL=3
     */
    private int codificarMoeda(String moeda) {
        switch (moeda.toUpperCase()) {
            case "USD": return 1;
            case "EUR": return 2;
            case "BRL": return 3;
            default:
                throw new IllegalArgumentException(
                    "Moeda nao suportada: " + moeda +
                    ". Suportadas: USD, EUR, BRL"
                );
        }
    }

    /**
     * DECODIFICAÇÃO DE MOEDAS: Código numérico legado → String moderna
     * (Para conversão bidirecional)
     */
    private String decodificarMoeda(int codigo) {
        switch (codigo) {
            case 1: return "USD";
            case 2: return "EUR";
            case 3: return "BRL";
            default: return "DESCONHECIDO";
        }
    }
}
