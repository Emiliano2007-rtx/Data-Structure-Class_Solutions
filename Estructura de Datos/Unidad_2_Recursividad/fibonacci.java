package Unidad_2_Recursividad;

import java.util.Scanner;

public class fibonacci {

    public static int fibonacciIterativo(int n){
        int total=0;
        int tm=n;
        int aux1=0,aux2=1;
        for(int x=0; x<tm; x++){
            System.out.println(total);
            total=aux1+aux2;
            aux2=aux1;
            aux1=total;
        }

    return total;
    }

    public static int fibonacciRecursivo(int n){
        if(n<=0){
            return 0;
        }else if(n==1){
            return 1;
        }else{
            return fibonacciRecursivo(n-1)+fibonacciRecursivo(n-2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ni;
        int nr;

        System.out.println("Ingrese un numero para obtener su serie de fibonacci iterativa");
        ni=sc.nextInt();
        System.out.println(fibonacciIterativo(ni));

        System.out.println("Ingrese un numero para obtener su serie de fibonacci recursivo");
        nr=sc.nextInt();
        System.out.println(fibonacciRecursivo(nr));
        
    }
}
