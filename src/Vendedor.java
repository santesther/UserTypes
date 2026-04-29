public class Vendedor extends Usuario{

    private int quantidadeDeVendas;
    private boolean administrador;


    public Vendedor(String nome, String email, String senha, boolean logado, int quantidadeDeVendas, boolean administrador) {
        super(nome, email, senha, logado);
        this.quantidadeDeVendas = quantidadeDeVendas;
        this.administrador = administrador;
    }

    public int getQuantidadeDeVendas() {
        return quantidadeDeVendas;
    }

    public void setQuantidadeDeVendas(int quantidadeDeVendas) {
        this.quantidadeDeVendas = quantidadeDeVendas;
    }

    public boolean isAdministrador() {
        return administrador;
    }

    public void realizarVenda(){
        quantidadeDeVendas++;
    }

    public String consultarVendas(){
        return "Vendas: " + getQuantidadeDeVendas();
    }


}
