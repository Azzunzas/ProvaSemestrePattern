public class VerificadorValorSuspeito {
    private double limiteMaximo;
    private double limiteMinimo;

    public VerificadorValorSuspeito(double limiteMinimo, double limiteMaximo) {
        super("Verificador de Valor Suspeito");
        this.limiteMinimo = limiteMinimo;
        this.limiteMaximo = limiteMaximo;
    }

    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        double valor = transacao.getValor();

        if (valor > limiteMaximo) {
            return ResultadoVerificacao.reprovado(
                    String.format("Valor R$%.2f excede o limite de R$%.2f", valor, limiteMaximo),
                    nomeVerificador
            );
        }

        if (valor < limiteMinimo) {
            return ResultadoVerificacao.reprovado(
                    String.format("Valor R$%.2f abaixo do mínimo de R$%.2f", valor, limiteMinimo),
                    nomeVerificador
            );
        }

        if (valor % 1000 == 0 && valor >= 5000) {
            ResultadoVerificacao resultado = ResultadoVerificacao.aprovado();
            resultado.adicionarAlerta("Valor arredondado suspeito detectado");
            return resultado;
        }

        return ResultadoVerificacao.aprovado();
    }
}
