public class ModeloAgressivo implements StrategiesRiscos{

    @Override
    public double calcularRisco(double valor){
        return valor * 1.5;
    }
}
