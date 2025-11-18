public class VerificadorGeolocalizacao extends VerificadorAntifraude{
    private Map<String, String> ultimasLocalizacoes; // usuarioId -> localização
    private Set<String> locaisRestritos;

    public VerificadorGeolocalizacao() {
        super("Verificador de Geolocalização");
        this.ultimasLocalizacoes = new HashMap<>();
        this.locaisRestritos = new HashSet<>(Arrays.asList(
                "País Restrito A", "País Restrito B", "Zona de Risco"
        ));
    }

    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        String localizacao = transacao.getLocalizacao();
        String usuarioId = transacao.getUsuarioId();

        // Verifica se é uma localização restrita
        if (locaisRestritos.contains(localizacao)) {
            return ResultadoVerificacao.reprovado(
                    "Transação originada de localização restrita: " + localizacao,
                    nomeVerificador
            );
        }

        // Verifica mudança geográfica impossível
        String ultimaLocalizacao = ultimasLocalizacoes.get(usuarioId);
        if (ultimaLocalizacao != null && !ultimaLocalizacao.equals(localizacao)) {
            if (locaisDistantes(ultimaLocalizacao, localizacao)) {
                return ResultadoVerificacao.reprovado(
                        String.format("Mudança geográfica impossível: %s → %s em curto período",
                                ultimaLocalizacao, localizacao),
                        nomeVerificador
                );
            }
        }

        // Atualiza última localização
        ultimasLocalizacoes.put(usuarioId, localizacao);

        return ResultadoVerificacao.aprovado();
    }

    private boolean locaisDistantes(String local1, String local2) {
        // Simulação simplificada - em produção usaria cálculo de distância real
        return (local1.contains("Brasil") && local2.contains("China")) ||
                (local1.contains("EUA") && local2.contains("Índia"));
    }
}
