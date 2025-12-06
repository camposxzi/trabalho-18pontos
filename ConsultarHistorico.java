import java.util.List;
import java.util.Scanner;

public class ConsultarHistorico {

    private static Usuario usuarioEncontrado;
    private static Emprestimo[] emprestimo;

    public static void consultarHistorico() {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o nome do usuário: ");
        String nomeDigitado = entrada.nextLine();


        System.out.println("\n=== HISTÓRICO DE EMPRÉSTIMOS ===");
        System.out.println("Usuário: " + usuarioEncontrado.getNome());
        System.out.println("--------------------------------");

        int totalEmprestimos = 0;
        
        for (Emprestimo emprestimo : emprestimo)
            if (!emprestimo.getNomeUsuario().equalsIgnoreCase(nomeDigitado)) {
            } else {
                totalEmprestimos++;
                System.out.println("Livro: " + emprestimo.getLivro().getClass());
                System.out.println("Data do empréstimo: " + emprestimo.getDataEmprestimo());
                System.out.println("Status: " + (emprestimo.getLivro().isDisponivel() ? "Ativo" : "Devolvido"));
                System.out.println("--------------------------------");
            }

        if (totalEmprestimos == 0) {
            System.out.println("Nenhum empréstimo encontrado para este usuário.");
        } else {
            System.out.println("Total de empréstimos realizados: " + totalEmprestimos);
        }
    }

    static void verificarExistenciaDoUsuario(String nomeUsuario, List<Usuario> usuarios) {
        Usuario usuarioEncontrado = null;
        for (Usuario u : usuarios) {
            if (u.getNome().equalsIgnoreCase(nomeUsuario)) {
                usuarioEncontrado = u;
                break;
            }
        }

        if (usuarioEncontrado == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }
    }
}
