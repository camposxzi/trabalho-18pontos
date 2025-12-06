import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Disponivel {
    public static void livros() {


        ArrayList<String> LivroD = new ArrayList<String>();
        LivroD.add("The Greatest Estate Developer");
        LivroD.add("Wind Breaker");
        LivroD.add("The Legend of the Northern Blade");
        LivroD.add("Player");
        LivroD.add("Viral Hit");
        LivroD.add("The Beginning After the End");
        Collections.sort(LivroD);
        for (String i : LivroD) {
            System.out.println(i);
        }
    }
}

