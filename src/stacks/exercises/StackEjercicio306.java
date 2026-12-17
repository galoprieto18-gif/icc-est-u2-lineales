package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio306 {
    
 
    public Deque<Integer> copiarPila(Deque<Integer> original) {

        Deque<Integer> aux = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();

        if(original == null || original.isEmpty()){
            return copia;
        }
        
        while(!original.isEmpty()) {
            aux.push(original.pop());
        }
        while(!aux.isEmpty()) { 
            Integer pila = aux.pop();
            original.push(pila);
            copia.push(pila);

        }
        return copia;
    }
    public void run () {

        System.out.println("\n ---------Ejercicio 306---------");

        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(3);
        pila.push(2);
        pila.push(1);
        
        Deque<Integer> copia = copiarPila(pila);
        System.out.println("[1,2,3]" + " = " + " Original y copia " + copia);

        Deque<Integer> pila2 = new ArrayDeque<>();
        Deque<Integer> copia2 = copiarPila(pila2);
        System.out.println("[]\t" + (pila2.isEmpty() || copia2.isEmpty() ? "Dos pilas vacías independientes ": copia2));

        Deque<Integer> pila3 = new ArrayDeque<>();
        pila3.push(5);
        pila3.push(5);
        Deque<Integer> copia3 = copiarPila(pila3);
        System.out.println("[5,5]\t" + (pila3.size()== 2|| copia3.size() == 2 ? "Ambas conversan los dos valores" : copia3));

    }
     


}
