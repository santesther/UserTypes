public class Atendente extends Usuario{

    private float valorEmCaixa;
    private boolean administrador;

    public Atendente(String nome, String email, String senha, boolean logado, float valorEmCaixa, boolean administrador) {
        super(nome, email, senha, logado);
        this.valorEmCaixa = valorEmCaixa;
        this.administrador = administrador;
    }

    public float getValorEmCaixa() {
        return valorEmCaixa;
    }

    public void setValorEmCaixa(float valorEmCaixa) {
        this.valorEmCaixa = valorEmCaixa;
    }

    public boolean isAdministrador() {
        return administrador;
    }

    public void receberPagamentos(float valor){
        valorEmCaixa += valor;
    }

    public void fecharCaixa(){
        System.out.println("Caixa fechado");
        System.out.println("Valor do dia: " + getValorEmCaixa());
    }

}
