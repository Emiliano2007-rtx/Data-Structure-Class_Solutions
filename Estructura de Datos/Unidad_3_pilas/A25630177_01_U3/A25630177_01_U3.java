package Unidad_3_pilas.A25630177_01_U3;

import java.util.Stack;
import java.util.*;

public class A25630177_01_U3 {
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();

        // Insertar los elementos 10,20 y 30
        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);

        System.out.println("El elemento de la cima es: "+pila.peek());
        System.out.println("El tamano de la pila es: "+pila.size());
        System.out.println("Los elementos de la pila son: "+pila);
        int elemento = pila.pop();

        System.out.println("Elemento eliminado: "+elemento);
        System.out.println("Los elementos de la pila son: "+pila);
        elemento=pila.pop();

        System.out.println("Elemento eliminado: "+elemento);
        System.out.println("Los elementos de la pila son: "+pila);
        elemento=pila.pop();

        System.out.println("Elemento eliminado: "+elemento);
        System.out.println("Los elementos de la pila son: "+pila);
        elemento=pila.pop();

        if(pila.isEmpty()){
            System.out.println("Pila vacia");
        }else{
            elemento=pila.pop();
            System.out.println("Elemento eliminado: "+elemento);
            System.out.println("Los elementos de la pila son: "+pila);
        }
    
    }
}
