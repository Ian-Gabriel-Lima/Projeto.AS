package Classes;

public class Admin extends Pessoa {

    private String senha;

    public Admin(String nome, String telefone, String senha) {
        super(nome, telefone);
        this.senha = senha;
    }

    public boolean login(String senhaDigitada) {
        return senha.equals(senhaDigitada);
    }
}
