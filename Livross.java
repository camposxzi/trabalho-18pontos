import java.util.ArrayList;
import java.util.Collections;

public class Livross {
    public static void livross() {


        ArrayList<String> Livro = new ArrayList<String>();
        Livro.add("The Greatest Estate Developer");
        Livro.add("Omniscient Reader's Viewpoint");
        Livro.add("Wind Breaker");
        Livro.add("The Legend of the Northern Blade");
        Livro.add("Return of the Blossoming Blade");
        Livro.add("Player");
        Livro.add("Villains Are Destined to Die");
        Livro.add("The Extra's Academy Survival Guide");
        Livro.add("Viral Hit");
        Livro.add("The Beginning After the End");
        Livro.add("Quest Supremacy");
        Collections.sort(Livro);
        for (String i : Livro) {
            System.out.println(i);
        }
    }
}
