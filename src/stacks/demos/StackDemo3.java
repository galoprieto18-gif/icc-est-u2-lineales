package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo3 {
    
    public void run(){

        System.out.println("\n=== Demo 3: Evaluación posfija ===");

    String[] expresiones = { "8 3 - 2 *", "7 2 /", "-4 2 *","5"};

    int[] validar = {10, 3, -8, 5};

    for (int i = 0; i < expresiones.length; i++) {

        int resultado = evaluate(expresiones[i]);

        check(resultado == validar[i]);

        System.out.println(expresiones[i] + " -> " + resultado);
    }
}

private int evaluate(String expression) {

    Deque<Integer> stack = new ArrayDeque<>();

    for (String token : expression.split(" ")) {

        if (token.equals("+") || token.equals("-")
                || token.equals("*") || token.equals("/")) {

            int b = stack.pop();
            int a = stack.pop();
            int resultado = 0;

            switch (token) {
                case "+":
                    resultado = a + b;
                    break;
                case "-":
                    resultado = a - b;
                    break;
                case "*":
                    resultado = a * b;
                    break;
                case "/":
                    resultado = a / b;
                    break;
            }

            stack.push(resultado);

        } else {
            stack.push(Integer.parseInt(token));
        }
    }

    return stack.pop();
    }
    private static void check(boolean ok) {
        if (!ok) {
            throw new AssertionError("Verificación fallida");
        }
    }

    
}

