
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        PessoaFisica pessoaFisica = new PessoaFisica(
            "Larissa Scarlat",
            "São Paulo - SP",
            "(11) 99999-9999",
            "larissa@email.com",
            "123.456.789-00",
            LocalDate.of(2000, 5, 15)
        );

        PessoaJuridica pessoaJuridica = new PessoaJuridica(
            "Scarlat Tech",
            "São Paulo - SP",
            "(11) 98888-8888",
            "contato@scarlattech.com",
            "12.345.678/0001-90",
            "Scarlat Tecnologia LTDA",
            "Scarlat Tech"
        );

        System.out.println("=== PESSOA FÍSICA ===");
        System.out.println("Nome: " + pessoaFisica.getNome());
        System.out.println("CPF: " + pessoaFisica.getDocumento());
        System.out.println("Endereço: " + pessoaFisica.getEndereco());
        System.out.println("Telefone: " + pessoaFisica.getTelefone());
        System.out.println("E-mail: " + pessoaFisica.getEmail());
        System.out.println("Nascimento: " + pessoaFisica.getDataNascimento());

        System.out.println("\n=== PESSOA JURÍDICA ===");
        System.out.println("Nome: " + pessoaJuridica.getNome());
        System.out.println("CNPJ: " + pessoaJuridica.getDocumento());
        System.out.println("Razão Social: " + pessoaJuridica.getRazaoSocial());
        System.out.println("Nome Fantasia: " + pessoaJuridica.getNomeFantasia());
        System.out.println("Endereço: " + pessoaJuridica.getEndereco());
        System.out.println("Telefone: " + pessoaJuridica.getTelefone());
        System.out.println("E-mail: " + pessoaJuridica.getEmail());
    }
}
