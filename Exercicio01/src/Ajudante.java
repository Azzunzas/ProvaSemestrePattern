public class Ajudante {
    private StrategyRelatorio estrategia;


    public void setEstrategia(StrategyRelatorio estrategia) {
        this.estrategia = estrategia;
    }

    public void relatoriosOn (Context contexto){
        if(estrategia == null){
            System.out.println("Nenhuma estrategia sendo usada");
        }


        String Aju = estrategia.gerarRelatorio(contexto);
        System.out.println("algoritmo " + estrategia.getNome());
    }

}
