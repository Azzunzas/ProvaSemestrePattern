import java.util.ArrayList;
import java.util.List;

public class ResultadoVerificacao {
    private boolean aprovado;
    private String motivo;
    private String etapaFalha;
    private List<String> alertas;

    public ResultadoVerificacao(boolean aprovado, String motivo, String etapaFalha) {
        this.aprovado = aprovado;
        this.motivo = motivo;
        this.etapaFalha = etapaFalha;
        this.alertas = new ArrayList<>();
    }

    public boolean isAprovado() { return aprovado; }
    public String getMotivo() { return motivo; }
    public String getEtapaFalha() { return etapaFalha; }
    public List<String> getAlertas() { return alertas; }

    public void adicionarAlerta(String alerta) {
        alertas.add(alerta);
    }

    public static ResultadoVerificacao aprovado() {
        return new ResultadoVerificacao(true, "Transação aprovada", null);
    }

    public static ResultadoVerificacao reprovado(String motivo, String etapa) {
        return new ResultadoVerificacao(false, motivo, etapa);
    }
}
