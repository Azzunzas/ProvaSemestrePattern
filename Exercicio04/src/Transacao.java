import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Transacao {
    private String id;
    private String usuarioId;
    private double valor;
    private String localizacao;
    private String dispositivo;
    private LocalDateTime dataHora;
    private String tipoTransacao;
    private Map<String, Object> metadados;

    public Transacao(String id, String usuarioId, double valor, String localizacao,
                     String dispositivo, String tipoTransacao) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.valor = valor;
        this.localizacao = localizacao;
        this.dispositivo = dispositivo;
        this.tipoTransacao = tipoTransacao;
        this.dataHora = LocalDateTime.now();
        this.metadados = new HashMap<>();
    }

    // Getters
    public String getId() { return id; }
    public String getUsuarioId() { return usuarioId; }
    public double getValor() { return valor; }
    public String getLocalizacao() { return localizacao; }
    public String getDispositivo() { return dispositivo; }
    public LocalDateTime getDataHora() { return dataHora; }
    public String getTipoTransacao() { return tipoTransacao; }
    public Map<String, Object> getMetadados() { return metadados; }

    public void adicionarMetadado(String chave, Object valor) {
        metadados.put(chave, valor);
    }

    @Override
    public String toString() {
        return String.format("Transação[ID=%s, Usuário=%s, Valor=R$%.2f, Local=%s]",
                id, usuarioId, valor, localizacao);
    }
}
