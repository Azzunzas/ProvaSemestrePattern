import java.util.HashMap;
import java.util.Map;

public class PainelControle implements ObservadorSensor{
    private String nome;
    private Map<String, String> ultimasLeituras;

    public PainelControle(String nome) {
        this.nome = nome;
        this.ultimasLeituras = new HashMap<>();
    }

    @Override
    public void atualizar(String tipoSensor, String regiao, double valor) {
        String chave = tipoSensor + " - " + regiao;
        ultimasLeituras.put(chave, String.format("%.2f", valor));
        System.out.println("  [PAINEL] " + nome + " - Exibindo: " + chave + " = " + valor);
    }

    public void exibirResumo() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  RESUMO DO PAINEL: " + nome);
        System.out.println("╠════════════════════════════════════════╣");
        for (Map.Entry<String, String> entry : ultimasLeituras.entrySet()) {
            System.out.println("║  " + entry.getKey() + ": " + entry.getValue());
        }
        System.out.println("╚════════════════════════════════════════╝");
    }
}
