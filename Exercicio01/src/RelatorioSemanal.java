public class RelatorioSemanal implements StrategyRelatorio{

    @Override
    public String gerarRelatorio(Context context){

        return "relatório Semanal: meios utilizados " +context.getMeio() + "valor do frete" + context.getFrete();
    }

    @Override
    public String getNome(){
        return " Relatório Semanal";
    }
}
