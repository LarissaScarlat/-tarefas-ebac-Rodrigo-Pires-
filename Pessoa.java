
public abstract class Pessoa {

    protected String nome;
    protected String endereco;
    protected String telefone;
    protected String email;

    public Pessoa(String nome, String endereco,
                  String telefone, String email) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
    }

    public abstract String getDocumento();

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }
}
