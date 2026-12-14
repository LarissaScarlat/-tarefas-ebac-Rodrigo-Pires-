
import java.time.LocalDate;

public class PessoaFisica extends Pessoa {

    private String cpf;
    private LocalDate dataNascimento;

    public PessoaFisica(String nome, String endereco,
                        String telefone, String email,
                        String cpf, LocalDate dataNascimento) {

        super(nome, endereco, telefone, email);

        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    @Override
    public String getDocumento() {
        return cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
}
