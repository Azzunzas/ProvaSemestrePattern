public class CadeiaAntifraude {
    private VerificadorAntifraude primeiroVerificador;
    private String nomeCadeia;

    public CadeiaAntifraude(String nomeCadeia) {
        this.nomeCadeia = nomeCadeia;
    }

    public void construirCadeia(VerificadorAntifraude... verificadores) {
        if (verificadores.length == 0) {
            throw new IllegalArgumentException("Cadeia deve ter pelo menos um verificador");
        }

        primeiroVerificador = verificadores[0];

        for (int i = 0; i < verificadores.length - 1; i++) {
            verificadores[i].setProximo(verificadores[i + 1]);
        }
    }

    public ResultadoVerificacao processar(Transacao transacao) {
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║  CADEIA: " + nomeCadeia);
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║  " + transacao);
        System.out.println("╠═══════════════════════════════════════════════════════════╣");

        ResultadoVerificacao resultado = primeiroVerificador.verificar(transacao);

        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        if (resultado.isAprovado()) {
            System.out.println("║  ✓ RESULTADO: TRANSAÇÃO APROVADA");
        } else {
            System.out.println("║  ✗ RESULTADO: TRANSAÇÃO REPROVADA");
            System.out.println("║    Etapa: " + resultado.getEtapaFalha());
            System.out.println("║    Motivo: " + resultado.getMotivo());
        }

        if (!resultado.getAlertas().isEmpty()) {
            System.out.println("║  ⚠ Alertas:");
            for (String alerta : resultado.getAlertas()) {
                System.out.println("║    - " + alerta);
            }
        }

        System.out.println("╚═══════════════════════════════════════════════════════════╝");

        return resultado;
    }

}
