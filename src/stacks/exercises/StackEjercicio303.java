package stacks.exercises;

import java.util.Stack;

public class StackEjercicio303 {
    
public Stack<Integer> extraerFinales(Stack<Integer> pila , int k){
   
    Stack<Integer> extraerUltimos = new Stack<>();
    if(pila == null || k < 0 || k > pila.size()){
        return extraerUltimos;
    }
    for (int i = 0; i < k ; i++) {
        extraerUltimos.push(pila.pop());
    }
    return extraerUltimos;
}
public void run(){

    System.out.println("\n -----Ejercicio 303------");

    Stack<Integer> p1 = new Stack<>();
        p1.push(1);
        p1.push(2);
        p1.push(3);
        
        int k1 = 2;
        Stack<Integer> ext1 = extraerFinales(p1, k1);
        System.out.println(p1 + ";" + ext1);
       
    Stack<Integer> p2 = new Stack<>();
        p2.push(1);
        
        int k2 = 5;
        Stack<Integer> ext2 = extraerFinales(p2, k2);
        System.out.println(p2 + ";" + k2 + "\t" + p2 + ";" + ext2);

     Stack<Integer> p3 = new Stack<>();
        p3.push(1);
        
        int k3 = 0;
        Stack<Integer> ext3 = extraerFinales(p3, k3);
        System.out.println(p1 + ";" + k3 + "\t" + ";" + ext3);
    }
}


