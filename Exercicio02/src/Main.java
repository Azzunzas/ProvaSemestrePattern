public class Main {

    public static void main(String[] args){

        Context context = new Context(
            10.00
        );

        Consultor consultor = new Consultor();
        consultor.calcular(context);
        consultor.setEstrategia(new ModeloAgressivo());
        consultor.calcular(context);
        consultor.setEstrategia(new ModeloConservador());
        consultor.calcular(context);
        consultor.setEstrategia(new ModeloModerado());



    }
}
