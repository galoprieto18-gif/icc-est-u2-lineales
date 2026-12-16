package stacks.exercises;
import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio302 {

    public String reverse(String text) {
        if (text == null) {
            return "";
        }
        Deque<Character> letras = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            letras.push(text.charAt(i));
        }

        String invert = "";
        while (!letras.isEmpty()) {
            invert = invert + letras.pop();
        }

        return invert;
    }

    public void run() {
        System.out.println(" '\n -----Ejercicio 302------");
        System.out.println("Java -> " + reverse("Java"));
        System.out.println("a b -> " + reverse("a b"));
        System.out.println("cadena vacía -> '" + reverse("") + "cadena vacía'");
    }
}

