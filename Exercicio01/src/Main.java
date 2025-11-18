public class Main {

    public static void main(String[] args) {

        Context cont = new Context(
                "rodovia", 10.00
        );

        Ajudante ajudante = new Ajudante();

        // Relatório diario
        ajudante.setEstrategia(new RelatorioDiario());
        ajudante.relatoriosOn(cont);

    }
}
