public class Estudante extends Usuario {
    private String matricula;
    private String curso;


    public Estudante(int id, String nome, String cpf, String email, String telefone, String matricula, String curso) {
        super( nome, cpf, email, telefone); this.matricula = matricula;
        this.curso = curso;
    }




    public void cadastrarUsuario() {
        System.out.println("Estudante cadastrado com sucesso!");
        System.out.println("Nome: " + getNome());
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso" + curso);
    }
    public void realizarEmprestimo() {
        System.out.println(getNome() +" realizou um empréstimo.");
    }
}