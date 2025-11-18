public class Context {

    private double frete;
    private String meio;

    public Context(String meio , double frete){
        this.frete = frete;
        this.meio = meio;
    }

    public double getFrete() {
        return frete;
    }

    public String getMeio() {
        return meio;
    }
}
