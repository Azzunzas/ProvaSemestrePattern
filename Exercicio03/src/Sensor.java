import java.util.ArrayList;
import java.util.List;

public abstract class Sensor implements SensorObservavel{
    private List<ObservadorSensor> observadores;
    private String regiao;
    private double valorAtual;

    public Sensor(String regiao) {
        this.regiao = regiao;
        this.observadores = new ArrayList<>();
    }

    @Override
    public void registrarObservador(ObservadorSensor observador) {
        observadores.add(observador);
        System.out.println("✓ Observador registrado em " + getTipo() + " - " + regiao);
    }

    @Override
    public void removerObservador(ObservadorSensor observador) {
        observadores.remove(observador);
        System.out.println("✗ Observador removido de " + getTipo() + " - " + regiao);
    }

    @Override
    public void notificarObservadores() {
        for (ObservadorSensor observador : observadores) {
            observador.atualizar(getTipo(), regiao, valorAtual);
        }
    }

    public void atualizarValor(double novoValor) {
        this.valorAtual = novoValor;
        System.out.println("\n→ Sensor " + getTipo() + " (" + regiao + ") atualizado: " + novoValor);
        notificarObservadores();
    }

    public double getValorAtual() {
        return valorAtual;
    }

    public String getRegiao() {
        return regiao;
    }

    protected abstract String getTipo();
}

