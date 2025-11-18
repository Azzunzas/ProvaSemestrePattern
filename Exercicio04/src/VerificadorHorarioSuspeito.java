public class VerificadorHorarioSuspeito extends VerificadorAntifraude{
    public VerificadorHorarioSuspeito() {
        super("Verificador de Horário Suspeito");
    }

    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        int hora = transacao.getDataHora().getHour();

        // Transações entre 2h e 5h da manhã são suspeitas
        if (hora >= 2 && hora <= 5 && transacao.getValor() > 1000) {
            return ResultadoVerificacao.reprovado(
                    String.format("Transação de alto valor em horário suspeito: %02d:00", hora),
                    nomeVerificador
            );
        }

        return ResultadoVerificacao.aprovado();
    }
}
