public class SensorPoluicao extends Sensor{
    public SensorPoluicao(String regiao) {
        super(regiao);
    }

    @Override
    protected String getTipo() {
        return "Poluição";
    }

}
