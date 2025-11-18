public class ModeloConservador implements StrategiesRiscos{

    @Override
    public double calcularRisco(double valor){
        return valor * 0.5;
    }
}
