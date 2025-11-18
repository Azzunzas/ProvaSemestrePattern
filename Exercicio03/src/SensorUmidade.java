public class SensorUmidade extends Sensor{
    public SensorUmidade(String regiao) {
        super(regiao);
    }

    @Override
    protected String getTipo() {
        return "Umidade";
    }
}
