public class Bibliotecaria extends Usuario {
    private String numeroFuncionario;

    public Bibliotecaria(String nome, String cpf, String email, String telefone, String numeroFuncionario) {
        super(nome, cpf, email, telefone);
        this.numeroFuncionario = numeroFuncionario;
    }

    public void gerenciarLivros() {
        System.out.println("Bibliotecaria " + getNome() + " (Funcionária #" + numeroFuncionario + ") está gerenciando livros.");
    }

    public void gerarRelatorios() {
        System.out.println("Bibliotecaria " + getNome() + " está gerando relatórios do sistema.");
    }

    public String getNumeroFuncionario() {
        return numeroFuncionario;
    }

    @Override
    public String toString() {
        return "Bibliotecaria{" +
                "numeroFuncionario='" + numeroFuncionario + '\'' +
                "} " + super.toString();
    }
}
