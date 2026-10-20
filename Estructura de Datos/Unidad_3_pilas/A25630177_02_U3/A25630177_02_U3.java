package Unidad_3_pilas.A25630177_02_U3;

import java.util.Scanner;
import java.util.Stack;

public class A25630177_02_U3 {

    static MiPila pila = new MiPila();


    static Scanner sc = new Scanner(System.in);

    public static void menu(){
        int op =0;
        int x;
        while (op!=6) {
            System.out.println("1.Meter 2.Sacar 3.Mostrar Cima "+"4.Mostrar Pila 5.Mostrar pila local 6.Salir");
            
            op=sc.nextInt();

            switch(op){

                case 1: 
                    if(pila.PilaLlena()){
                        System.out.println("Pila llena");
                    }else{
                        System.out.println("Escriba un valor a insertar");
                        x=sc.nextInt();
                        pila.Meter(x);
                    }
                    
                break;

                case 2:
                    if(pila.PilaVacia()){
                        System.out.println("Pila Vacia");
                    }else{
                        x=pila.Sacar();
                        System.out.println("El elemento eliminado es:"+x);
                    }
                break;

                case 3:
                    if(pila.PilaVacia()){
                        System.out.println("Pila Vacia");
                    }else{
                        x=pila.MostrarCima();
                        System.out.println("El elemento de la cima es:"+x);
                    }
                break;

                case 4:
                    if(pila.PilaVacia()){
                        System.out.println("Pila Vacia");
                    }else{
                        System.out.println("Los elementos de la pila son:");
                        pila.MostrarPila();
                    }
                break;

                case 5:

                if(pila.PilaVacia()){
                    System.out.println("Pila Vacia");
                }else{
                    int [] arr = new int[pila.getTmax()];
                    arr=pila.getPila();
                    System.out.println("Los elementos de la pila son: ");

                    for(int j=0; j<pila.getCima(); j++){
                        System.out.println(arr[j]);
                        if(j<pila.getCima()-1){
                            System.out.println("");
                        }
                    }
                }    
                break;
            }
        }
    } 


    public static void main(String[] args) {
        
        menu();

    }
}
