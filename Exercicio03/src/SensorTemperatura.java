public class SensorTemperatura extends Sensor{
    public SensorTemperatura(String regiao) {
        super(regiao);
    }

    @Override
    protected String getTipo() {
        return "Temperatura";
    }
}
