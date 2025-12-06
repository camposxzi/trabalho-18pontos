import java.time.LocalDate;

public class Autor {
    private int id;
    private String nome;
    private LocalDate dataCadastro;
    private static int count;

    public Autor(String nome) {
        this.id = ++count;
        this.nome = nome;
        this.dataCadastro = LocalDate.now();
    }
}