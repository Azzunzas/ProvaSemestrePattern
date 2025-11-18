import java.util.List;

public class VerificadorHistoricoUsuario extends VerificadorAntifraude{
    private Map<String, List<Transacao>> historicoUsuarios;
    private Map<String, Integer> tentativasRecentes;

    public VerificadorHistoricoUsuario() {
        super("Verificador de Histórico do Usuário");
        this.historicoUsuarios = new HashMap<>();
        this.tentativasRecentes = new HashMap<>();
    }

    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        String usuarioId = transacao.getUsuarioId();

        // Verifica usuário novo (sem histórico)
        if (!historicoUsuarios.containsKey(usuarioId)) {
            if (transacao.getValor() > 1000) {
                return ResultadoVerificacao.reprovado(
                        "Usuário novo tentando transação de alto valor",
                        nomeVerificador
                );
            }
            historicoUsuarios.put(usuarioId, new ArrayList<>());
        }

        // Verifica tentativas múltiplas
        int tentativas = tentativasRecentes.getOrDefault(usuarioId, 0);
        if (tentativas > 3) {
            return ResultadoVerificacao.reprovado(
                    "Múltiplas tentativas de transação em curto período",
                    nomeVerificador
            );
        }

        // Verifica padrão de valor
        List<Transacao> historico = historicoUsuarios.get(usuarioId);
        if (!historico.isEmpty()) {
            double mediaHistorico = historico.stream()
                    .mapToDouble(Transacao::getValor)
                    .average()
                    .orElse(0);

            if (transacao.getValor() > mediaHistorico * 5) {
                return ResultadoVerificacao.reprovado(
                        String.format("Valor R$%.2f muito acima da média histórica R$%.2f",
                                transacao.getValor(), mediaHistorico),
                        nomeVerificador
                );
            }
        }

        // Registra transação no histórico
        historico.add(transacao);
        tentativasRecentes.put(usuarioId, tentativas + 1);

        return ResultadoVerificacao.aprovado();
    }

    public void limparTentativasRecentes(String usuarioId) {
        tentativasRecentes.put(usuarioId, 0);
    }
}
