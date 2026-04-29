//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("esther", "esther@email.com", "123456", true, false);
        System.out.println(gerente.getNome());
        System.out.println(gerente.getEmail());
        System.out.println(gerente.getSenha());
        System.out.println(gerente.isLogado());
        System.out.println(gerente.isAdmistrador());
        gerente.realizarLogin();
        System.out.println(gerente.isLogado());
        gerente.alterarDados("Esther gomes", "esther2@email.com");
        System.out.println(gerente.getNome());
        System.out.println(gerente.getEmail());
        System.out.println(gerente.getSenha());
        gerente.alterarSenha("87654321");
        System.out.println(gerente.getSenha());
        gerente.realizarLogoff();
        System.out.println(gerente.isLogado());
    }
}