package Unidad_2_Recursividad;

import java.util.Scanner;

public class factorial {

    public static int FactorialIterativo(int n){

        for(int i=n-1; i>0; i--){
            n=n*i;
        }
        return n;
    }

    public static int FactorialRecursivo(int n){

        if(n==0){
            return 1;
        }else{
            return n * FactorialRecursivo(n-1);
        }
    }


    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);

        int ni,nr;

        System.out.println("Ingresa un numero para calcular su factorial iterativo");
        ni=sc.nextInt();
        System.out.println(FactorialIterativo(ni));

        System.out.println("Ingresa un numero para calcular su factorial recursivo");
        nr=sc.nextInt();
        System.out.println(FactorialRecursivo(nr));


    }
}
