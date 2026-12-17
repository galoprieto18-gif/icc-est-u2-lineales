package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio307 {

    public int eliminarApariciones(Deque<Integer> pila, int valor){
        
        Deque<Integer> aux = new ArrayDeque<>();

        int eliminarApariciones = 0;

        if(pila == null || pila.isEmpty()) {
            return 0;
        
        }

        while(!pila.isEmpty()){
            Integer actual = pila.pop();
            if(actual.equals(valor)){
                eliminarApariciones ++;
            }else{
                aux.push(actual);
            }
        }
        
        while(!aux.isEmpty()){
            pila.push(aux.pop());
        }

        return eliminarApariciones;
    }
    public void run(){
        
        System.out.println("\n --------Ejercicio 307-------");

        Deque<Integer> pila1 = new ArrayDeque<>();
        pila1.push(7);
        pila1.push(2);
        pila1.push(4);
        pila1.push(2);
        int elim1 = eliminarApariciones(pila1, 2);
        System.out.println("[2, 4, 2, 7]; 2\t" + pila1 + "; " + elim1);

        Deque<Integer> pila2 = new ArrayDeque<>();
        pila2.push(3);
        pila2.push(1);
        int elim2 = eliminarApariciones(pila2, 8);
        System.out.println("[1, 3]; 8\t" + pila2 + "; " + elim2);

        Deque<Integer> pila3 = new ArrayDeque<>();
        pila3.push(5);
        pila3.push(5);
        int elim3 = eliminarApariciones(pila3, 5);
        System.out.println("[5, 5]; 5\t" + pila3 + "; " + elim3);
    }
}

