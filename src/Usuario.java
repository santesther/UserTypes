public class Usuario {

    private String nome;
    private String email;
    private String senha;
    boolean logado;

    public Usuario(String nome, String email, String senha, boolean logado) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.logado = false;
    }

    public Usuario() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public boolean isLogado() {
        return logado;
    }

    public void setLogado(boolean logado) {
        this.logado = logado;
    }

    public void realizarLogin() {
        logado = true;
        System.out.println("Login realizado");
    }

    public void realizarLogoff() {
        logado = false;
        System.out.println("Logoff realizado");
    }

    public void alterarDados(String nome, String email){
        if (logado){
            setNome(nome);
            setEmail(email);
        } else {
            System.out.println("Não é possível alterar seus dados sem estar logado");
        }
    }

    public void alterarSenha(String senha){
        if (logado){
            setSenha(senha);
        } else {
            System.out.println("Não é possível alterar sua senha sem estar logado");
        }
    }
}
