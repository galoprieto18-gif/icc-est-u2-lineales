package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio308 {

    public int diagnosticarDelimitadores(String texto) {
        Deque<Character> pila = new ArrayDeque<>();

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                pila.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (pila.isEmpty()) {
                    return i;
                }
                char tope = pila.pop();
                if (!coinciden(tope, c)) {
                    return i;
                }
            }
        }

        if (!pila.isEmpty()) {
            return texto.length();
        }
        return -1;
    }

    private boolean coinciden(char abre, char cierra) {
        return (abre == '(' && cierra == ')') ||
               (abre == '[' && cierra == ']') ||
               (abre == '{' && cierra == '}');
    }

    public void run() {
        System.out.println("\n--------Ejercicio 308-------");

        String[] signos = {"([)]", "a)", "a(", "{[]}"};
        for (int i = 0; i < signos.length; i++) {
            int res = diagnosticarDelimitadores(signos[i]);
            System.out.println(signos[i] + "\t" + res);
        }
    }
}

