package lineales;

import java.util.Stack;

import models.Persona;

public class StackEjemplos {
    

    public StackEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();

    }

    
    private void runEjemplo4() {
       
        System.out.println("\nE4-> Validador");
        //(a + b ) -> TRUE5|
        //(a + b} - > FALSE 
        //[a + b) - > FALSE 
        //{(a) + (a + b)} -> TRUE
        //{(a) + (a + b)] -> TRUE
        //{[a] + {a + b}) -> TRUE
        //([a + {a + b}]) -> FALSE
        String l = "(()[])";
        Stack<Character> s = new Stack<>();

        for (char c : l.toCharArray()) {

            if (c == '(' || c == '[' || c == '{') 
                s.push(c);
            
            if (c == ')' || c == ']' || c == '}') {
                
                char u = s.pop();
                if ((u == '(' && c == ')') || (u == '[' && c == ']') || (u == '{' && c == '}')) {
                    continue;
                } else {
                    System.out.println("FALSE");
                    return;
                }
            }
        }
            
        if(s.isEmpty()) {

        //Si la pila está vacia, todos los símbolos se cerraron.
        System.out.println("TRUE");

        }else {
            
        //La pila no está vacía, algunos simbolos faltaron de cerrarse.
        System.out.println("FALSE");
        }
    }





    private void runEjemplo3() {
        System.out.println(" \nE3 -> Stack de Objetos");

        Stack<Persona> stack = new Stack<>();

        stack.push(new Persona(1, "Juan", 20));
        stack.push(new Persona(2, "Maria", 22));
        stack.push(new Persona(3, "Ana", 24));
        stack.push(new Persona(4, "Pedro", 25));
        stack.push(new Persona(5, "Juan", 30));

        // System.out.println(stack);
        System.out.println("Pila\t" + stack);
        Persona p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Persona p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamanio\n" + stack.size());

    }


    private void runEjemplo2() {
        System.out.println(" \nE2 - Stack");

        Stack<Integer> stack = new Stack<>();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.peek());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.pop());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Pila\t" + stack);
    }

    private void runEjemplo1() {
      System.out.println( "E1 - Stack con arreglo");
    
      int [] stack = new int[5];
      int size = 0;

      stack[size++] = 10;
      stack[size++] = 20;
      stack[size++] = 30;

      //Peek
      System.out.println("Top: " + stack[size-1]);

      //Pop
      int value = stack[--size];

      System.out.println("Saque -> " + value);
      System.out.println("New Top -> " + stack[size-1]);
      System.out.println("Tamanio -> " + size);
      System.out.println("Tamanio -> " + stack.length);
   

    }
}
