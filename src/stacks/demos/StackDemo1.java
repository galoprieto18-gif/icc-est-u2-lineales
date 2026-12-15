package stacks.demos;
    
         
import java.util.ArrayDeque;
import java.util.Deque;
         
public class StackDemo1 {
    
    public void run() {

         System.out.println("\n---- Demo 1: Validación de delimitadores -----");
         
        String[] l = {"([])", "([)]", "", "(", ")", "a{b[c]}"};
        boolean[] validar = {true, false, true, false, false, true};

        for (int i = 0; i < l.length; i++) {

            
            boolean result = balanced(l[i]);
            check(result == validar[i]);

            System.out.println("\"" + l[i] + "\" -> "
                    + (result ? "válido" : "inválido"));
        }
    }

    private static boolean balanced(String text) {

        Deque<Character> stack = new ArrayDeque<>();
        String abierto = "([{";
        String cerrado = ")]}";

        for (char c : text.toCharArray()) {

            if (abierto.indexOf(c) >= 0) {
                stack.push(c);

            } else if (cerrado.indexOf(c) >= 0) {
                int kind = cerrado.indexOf(c);

                if (stack.isEmpty() || stack.pop() != abierto.charAt(kind)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private static void check(boolean ok) {
        if (!ok) {
            throw new AssertionError("Verificación fallida");
        }
    }
}
