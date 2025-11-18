import java.util.*;

public class VerificadorDispositivo extends VerificadorAntifraude{
    private Map<String, Set<String>> dispositivosConhecidos; // usuarioId -> dispositivos
    private Set<String> dispositivosComprometidos;

    public VerificadorDispositivo() {
        super("Verificador de Dispositivo");
        this.dispositivosConhecidos = new HashMap<>();
        this.dispositivosComprometidos = new HashSet<>(Arrays.asList(
                "DEVICE-HACKED-001", "DEVICE-MALWARE-002"
        ));
    }

    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        String dispositivo = transacao.getDispositivo();
        String usuarioId = transacao.getUsuarioId();

        // Verifica dispositivos comprometidos
        if (dispositivosComprometidos.contains(dispositivo)) {
            return ResultadoVerificacao.reprovado(
                    "Dispositivo identificado como comprometido: " + dispositivo,
                    nomeVerificador
            );
        }

        // Verifica dispositivo novo
        Set<String> dispositivos = dispositivosConhecidos.get(usuarioId);
        if (dispositivos == null) {
            dispositivos = new HashSet<>();
            dispositivosConhecidos.put(usuarioId, dispositivos);
        }

        if (!dispositivos.contains(dispositivo)) {
            if (transacao.getValor() > 2000) {
                return ResultadoVerificacao.reprovado(
                        "Dispositivo novo tentando transação de alto valor",
                        nomeVerificador
                );
            }

            ResultadoVerificacao resultado = ResultadoVerificacao.aprovado();
            resultado.adicionarAlerta("Novo dispositivo detectado: " + dispositivo);
            dispositivos.add(dispositivo);
            return resultado;
        }

        return ResultadoVerificacao.aprovado();
    }

}
