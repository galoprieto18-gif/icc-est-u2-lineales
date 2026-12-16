package stacks.exercises;

import java.util.Stack;

public class StackEjercicio305 {
    
    public int convertirABinario(int num){
       
        if(num <= 0) {
           return 0;
        }

        Stack<Integer> residuos = new Stack<>();
        int actual = num;

        while(actual > 0){
            int residuo = actual % 2;
            residuos.push(residuo);
            actual = actual/2;

        }
        int result = 0;
        while(!residuos.isEmpty()){
            result = result * 10 + residuos.pop();
        }
        return result;

    }
    public void run (){
        System.out.println("\n ------ Ejercicio 305-----");
        System.out.println("13\t" + convertirABinario(13));
        System.out.println("8\t" + convertirABinario(8));
        System.out.println("0\t" + convertirABinario(0));
    }
}

