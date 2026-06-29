package Classes;

public class Cliente extends Pessoa {

    private int id;
    private String endereco;

    public Cliente(int id, String nome, String telefone, String endereco) {
        super(nome, telefone);
        this.id = id;
        this.endereco = endereco;
    }

    public Cliente() {
        super();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nome='" + getNome() + '\'' +
                ", telefone='" + getTelefone() + '\'' +
                ", endereco='" + endereco + '\'' +
                '}';
    }
}