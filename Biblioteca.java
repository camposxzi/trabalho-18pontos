import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Biblioteca {

    static List<Livro> livros;
    List<Usuario> usuarios;
    List<Autor> autores;
    private int usuario;
    int tematrsos= 1;

    Biblioteca() {

        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
        autores = new ArrayList<>();

        carregarDadosIniciais();
    }

     public void carregarDadosIniciais() {
        livros.add(new Livro("1984", new Autor("George Orwell")));
        livros.add(new Livro("Dom Casmurro", new Autor("Machado de Assis")));
        livros.add(new Livro("O Senhor dos Anéis", new Autor("J.R.R. Tolkien")));

       usuarios.add(new Usuario("Gustavo", "123.456.789-11", "gustavo@gustavo.com", "3112345678"));
       // usuarios.add(new Usuario("Pedro"));
       // usuarios.add(new Usuario("Carlos"));
    }

    static void exibirLivros() {
        System.out.println("Livros disponíveis:");
        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    void exibirUsuarios() {
        System.out.println("Usuários cadastrados:");
        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }

    void RealizarEmpréstimo() {

        exibirLivros();

        System.out.print("Digite o ID do livro desejado: ");
        int idLivro = new Scanner(System.in).nextInt();

       Livro livro = livros.get(idLivro);

        if (livro == null | livro.getId() == idLivro) {
            System.out.println("Livro não disponível.");
            return;
        }

        System.out.print("Digite seu nome completo: ");
        String nomeUsuario = new Scanner(System.in).next();

        exibirUsuarios (nomeUsuario);

        int i = 3;
        if ( i <=3) {
            System.out.println("Usuáriotem menosde 3 emprestimos");
            return;
        }

        if (tematrsos==1) {
            System.out.println("Usuário tem empréstimos vencidos ");
            return;
        }

        System.out.println("Empréstimo realizado! Devolução até: " + livro.getDataCadastro() );

    }

    private void exibirUsuarios(String nomeUsuario) {
    }

    void menu() {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Listar livros");
            System.out.println("2. Listar usuários");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    exibirLivros();
                    break;
                case 2:
                    exibirUsuarios();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
