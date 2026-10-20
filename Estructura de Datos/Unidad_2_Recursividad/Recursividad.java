package Unidad_2_Recursividad;

import java.util.Scanner;

public class Recursividad {

    static Scanner sc = new Scanner(System.in);

    public static int SumaIterativo(int n){

        // suma = n + n-1 + n-2 ...

        int suma = 0;

        for(int j=5; j>0; j--){
            suma = suma + j;
        }

        return suma;
    }

    public static int SumaRecursiva(int n){
        
        if(n==1){
            return 1; // caso base
        }else{
            return n + SumaRecursiva(n-1);
        }
        
        // return n + SumaRecursiva(n);
    }

    public static void main(String[] args) {
        System.out.println("Proporcione el valor de N:");
        int n = sc.nextInt();
        System.out.println("La suma iterativa de los valores comprendidos entre 1 y " + n);
        long inicio = System.nanoTime();
        System.out.println(SumaIterativo(n));
        long fin = System.nanoTime();
        long tiempoitera = fin - inicio;
        System.out.println("Tiempo iterativo: "+tiempoitera);
        
        System.out.println("La suma recursiva de los valores comprendidos entre 1 y " + n);
        inicio = System.nanoTime();
        System.out.println(SumaRecursiva(n));
        fin=System.nanoTime();
        long tiemporecursivo = fin - inicio;
        System.out.println("Tiempo recursivo: "+tiemporecursivo);

        if(tiemporecursivo < tiempoitera){
            System.out.println("El Recursivo es mejor");
        }else{
            System.out.println("El Iterativo es mejor");
        }
    }
}
