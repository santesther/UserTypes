public class Gerente extends Usuario {

    private boolean admistrador;


    public Gerente(String nome, String email, String senha, boolean logado, boolean admistrador) {
        super(nome, email, senha, logado);
        this.admistrador = true;
    }

    public Gerente(){
    }

    public boolean isAdmistrador() {
        return admistrador;
    }

    public String gerarRelatorioFinanceiro(){
        return "gerado relatorio financeiro";
    }

    public String consultarVendas(){
        return "vendas: ";
    }

}
