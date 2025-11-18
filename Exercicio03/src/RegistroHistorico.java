import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class RegistroHistorico implements ObservadorSensor {
    private List<String> historico;
    private SimpleDateFormat formatoData;

    public RegistroHistorico() {
        historico = new ArrayList<>();
        formatoData = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }

    @Override
    public void atualizar(String tipoSensor, String regiao, double valor) {
        String timestamp = formatoData.format(new Date());
        String registro = String.format("[%s] %s - %s: %.2f",
                timestamp, regiao, tipoSensor, valor);
        historico.add(registro);
        System.out.println("  [HISTÓRICO] Registrado: " + registro);
    }

    public void exibirHistorico(int ultimosN) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║  HISTÓRICO - Últimas " + ultimosN + " leituras");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        int inicio = Math.max(0, historico.size() - ultimosN);
        for (int i = inicio; i < historico.size(); i++) {
            System.out.println("║  " + historico.get(i));
        }
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}
