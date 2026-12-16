package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio301 {


    public void run() {

        System.out.println("\n -----Ejercicio 301------");

        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(4);
        pila.push(7);

        String registro;
        if (pila.isEmpty()) {
            registro = "Pila vacía";
        } else {
            registro = "" + pila.peek();
        }

        String extraccion;
        if (pila.isEmpty()) {
            extraccion = "Pila vacía";
        } else {
            extraccion = "" + pila.pop();
        }

        System.out.println(registro + ", " + extraccion + ", " + pila.size());

        Deque<Integer> vacia = new ArrayDeque<>();
        String rPop;
        if (vacia.isEmpty()) {
            rPop = "Pila vacía";
        } else {
            rPop = "" + vacia.pop();
        }

        String rPeek;
        if (vacia.isEmpty()) {
            rPeek = "Pila vacía";
        } else {
            rPeek = "" + vacia.peek();
        }

        System.out.println(rPop + ", " + rPeek);
    }
}



