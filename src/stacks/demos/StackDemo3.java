package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo3 {
<<<<<<< HEAD
    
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
=======

    public void run() {
        System.out.println("\n=== Demo 3: Evaluación posfija ===");

        // Casos válidos
        String[] expresiones = {"8 3 - 2 *", "7 2 /", "-4 2 *", "5"};
        int[] validar = {10, 3, -8, 5};

        for (int i = 0; i < expresiones.length; i++) {
            int resultado = evaluate(expresiones[i]);
            check(resultado == validar[i]);
            System.out.println("\"" + expresiones[i] + "\" -> " + resultado);
        }

        // Casos con error esperado: se controlan para no interrumpir la ejecución
        String[] invalidas = {"2 +", "2 3", "4 0 /", "x"};

        for (String expresion : invalidas) {
            try {
                evaluate(expresion);
                System.out.println("\"" + expresion + "\" -> ERROR: debió lanzar excepción");
            } catch (NumberFormatException e) {
                System.out.println("\"" + expresion + "\" -> Error esperado (token inválido): " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("\"" + expresion + "\" -> Error esperado: " + e.getMessage());
            }
        }
    }

    private static int evaluate(String expression) {
        if (expression.isBlank()) {
            throw new IllegalArgumentException("Expresión vacía");
        }

        Deque<Integer> stack = new ArrayDeque<>();

        for (String token : expression.strip().split("\\s+")) {
            if (!token.equals("+") && !token.equals("-")
                    && !token.equals("*") && !token.equals("/")) {
                stack.push(Integer.parseInt(token));
                continue;
            }

            if (stack.size() < 2) {
                throw new IllegalArgumentException("Operandos insuficientes");
            }

            int right = stack.pop();
            int left = stack.pop();
            int result;

            switch (token) {
                case "+": result = left + right; break;
                case "-": result = left - right; break;
                case "*": result = left * right; break;
                default:
                    if (right == 0) {
                        throw new IllegalArgumentException("División por cero");
                    }
                    result = left / right;
            }

            stack.push(result);
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Operandos sobrantes");
        }

        return stack.pop();
    }

>>>>>>> pc-stack-2
    private static void check(boolean ok) {
        if (!ok) {
            throw new AssertionError("Verificación fallida");
        }
    }
<<<<<<< HEAD

    
}

=======
}
>>>>>>> pc-stack-2
