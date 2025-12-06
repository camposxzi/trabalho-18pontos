import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        System.out.println("---- SISTEMA BIBLIOTECA ----");

        do {
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Listar Livros");
            System.out.println("3. Cadastrar Usuário");
            System.out.println("4. Realizar Empréstimo");
            System.out.println("5. Devolver Livro");
            System.out.println("6. Consultar Histórico");
            System.out.println("7. Sair");
            System.out.println("Digite sua opção:");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao ) {
                    case 1:
                        System.out.println("Opção selecionada: Cadastrar livro\n");
                        break;
                    case 2:
                        System.out.println("Opção selecionada: Listar Livros\n");
                        ListagemDeLivros.listagemdelivros();
                        break;
                    case 3:
                        System.out.println("Opção selecionada: Cadastrar Usuário");
                        break;
                    case 4:
                        System.out.println("Opção selecionada: Realizar Empréstimo");
                        break;
                    case 5:
                        System.out.println("Opção selecionada: Devolver Livro");
                        break;
                    case 6:
                        System.out.println("Opção selecionada: Consultar Histórico\n");
                        ConsultarHistorico.consultarHistorico();
                        break;
                    case 7:
                        System.out.println("Saindo do sistema. Até mais!");
                        break;
                    default:
                        System.out.println("Opção inválida. Por favor, verifique novamente.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
                opcao = 0;
            }
            System.out.println();
        } while (opcao != 7);

        scanner.close();

    }
}