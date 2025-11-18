public abstract class VerificadorAntifraude {
    protected VerificadorAntifraude proximoVerificador;
    protected String nomeVerificador;

    public VerificadorAntifraude(String nome) {
        this.nomeVerificador = nome;
    }

    // Método para encadear verificadores
    public VerificadorAntifraude setProximo(VerificadorAntifraude proximo) {
        this.proximoVerificador = proximo;
        return proximo; // Retorna o próximo para permitir encadeamento fluente
    }

    // Método template que define o fluxo
    public ResultadoVerificacao verificar(Transacao transacao) {
        System.out.println("  ├─ " + nomeVerificador + "...");

        // Executa a verificação específica
        ResultadoVerificacao resultado = executarVerificacao(transacao);

        if (!resultado.isAprovado()) {
            System.out.println("  │  ✗ REPROVADO: " + resultado.getMotivo());
            return resultado;
        }

        System.out.println("  │  ✓ Aprovado");

        // Se aprovado e há próximo verificador, continua a cadeia
        if (proximoVerificador != null) {
            return proximoVerificador.verificar(transacao);
        }

        // Se não há próximo, a transação passou por toda a cadeia
        return ResultadoVerificacao.aprovado();
    }

    // Método abstrato que cada verificador específico deve implementar
    protected abstract ResultadoVerificacao executarVerificacao(Transacao transacao);
}
