public class RelatorioDiario implements StrategyRelatorio{

    @Override
    public String gerarRelatorio(Context context){

        return "relatório diario:" +context.getMeio() + "valor do frete" + context.getFrete();
    }

    @Override
    public String getNome(){
        return " Relatório Diario";
    }

}
