import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class VerificadorTipoTransacao extends VerificadorAntifraude{

    private Set<String> tiposRestritos;

    public VerificadorTipoTransacao() {
        super("Verificador de Tipo de Transação");
        this.tiposRestritos = new HashSet<>(Arrays.asList(
                "CRIPTO", "APOSTAS", "TRANSFERENCIA_INTERNACIONAL_RAPIDA"
        ));
    }

    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        String tipo = transacao.getTipoTransacao();

        if (tiposRestritos.contains(tipo) && transacao.getValor() > 5000) {
            return ResultadoVerificacao.reprovado(
                    "Tipo de transação de alto risco com valor elevado: " + tipo,
                    nomeVerificador
            );
        }

        return ResultadoVerificacao.aprovado();
    }
}
