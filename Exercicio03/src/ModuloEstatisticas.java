import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ModuloEstatisticas implements ObservadorSensor{
    private Map<String, List<Double>> dados;

    public ModuloEstatisticas() {
        dados = new HashMap<>();
    }

    @Override
    public void atualizar(String tipoSensor, String regiao, double valor) {
        String chave = tipoSensor + " - " + regiao;
        dados.putIfAbsent(chave, new ArrayList<>());
        dados.get(chave).add(valor);
        System.out.println("  [ESTATÍSTICAS] Calculando média para " + chave);
    }

    public void exibirEstatisticas() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  ESTATÍSTICAS");
        System.out.println("╠════════════════════════════════════════╣");
        for (Map.Entry<String, List<Double>> entry : dados.entrySet()) {
            List<Double> valores = entry.getValue();
            double media = valores.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
            double max = valores.stream().mapToDouble(Double::doubleValue).max().orElse(0.0);
            double min = valores.stream().mapToDouble(Double::doubleValue).min().orElse(0.0);

            System.out.printf("║  %s%n", entry.getKey());
            System.out.printf("║    Média: %.2f | Min: %.2f | Max: %.2f%n", media, min, max);
        }
        System.out.println("╚════════════════════════════════════════╝");
    }
}
