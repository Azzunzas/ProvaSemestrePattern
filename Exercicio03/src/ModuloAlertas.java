import java.util.HashMap;
import java.util.Map;

public class ModuloAlertas implements ObservadorSensor{
    private Map<String, Double> limites;

    public ModuloAlertas() {
        limites = new HashMap<>();
        // Configuração de limites padrão
        limites.put("Temperatura", 35.0);
        limites.put("Umidade", 80.0);
        limites.put("Poluição", 150.0);
    }

    public void configurarLimite(String tipoSensor, double limite) {
        limites.put(tipoSensor, limite);
    }

    @Override
    public void atualizar(String tipoSensor, String regiao, double valor) {
        Double limite = limites.get(tipoSensor);
        if (limite != null && valor > limite) {
            System.out.println("  [ALERTA] ⚠️ " + tipoSensor + " em " + regiao +
                    " excedeu o limite! Valor: " + valor + " | Limite: " + limite);
        } else {
            System.out.println("  [ALERTA] ✓ " + tipoSensor + " em " + regiao +
                    " dentro dos parâmetros normais: " + valor);
        }
    }
}
