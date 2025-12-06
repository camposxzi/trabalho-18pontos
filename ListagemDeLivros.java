 import java.util.InputMismatchException;
 import java.util.Scanner;

public class ListagemDeLivros {
        public static void listagemdelivros() {
            Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        System.out.println("Deseja ver todos ou disponiveis?");

        do {
            System.out.println("1. ver todos");
            System.out.println("2. ver disponiveis");
            System.out.println("3. voltar");
            System.out.println(" Digite sua opcao:");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.println("Opcao selecionada: Ver todos\n");
                        Livross.livross();
                        break;
                    case 2:
                        System.out.println("Opcao selecionada: Ver disponiveis\n");
                        Biblioteca.exibirLivros();
                        break;
                    case 3:
                        System.out.println("Opcao selecionada: Voltar\n");
                        return;
                    default:
                        System.out.println("Entrada inválida. Por favor, digite um número.\n");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite apenas números.\n");
                scanner.nextLine();
                opcao = 0;
            }
            System.out.println();
        } while (opcao != 3);

        scanner.close();
    }
}





