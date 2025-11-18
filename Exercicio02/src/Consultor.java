public class Consultor {
    private StrategiesRiscos estrategia;


    public void setEstrategia(StrategiesRiscos estrategia) {
        this.estrategia = estrategia;
    }

    public void calcular(Context contexto){
        if(estrategia == null){
            System.out.println("Nenhuma estrategia sendo usada");
        }

        double rest = estrategia.calcularRisco(contexto.getValor());
    }
}
