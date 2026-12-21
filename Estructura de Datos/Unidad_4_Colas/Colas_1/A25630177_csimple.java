/*
Implementación de una cola con datos abstractos
 */
package Unidad_4_Colas.Colas_1;
import java.util.*;

public class A25630177_csimple{
    public static void menu(){
        Csimple csimple=new Csimple();
        Scanner sc=new Scanner(System.in);
        int op=0,x=0;
        while(op!=6){
            System.out.println("1.Encolar  2.Desencolar  3.Mostrar Frente  4.Mostrar Cola  5.Mostrar Cola Local  6.Salir");
            op=sc.nextInt();
            switch(op){
                case 1: //Encolar
                    if(csimple.ColaLlena()){
                        System.out.println("La cola esta llena");
                    }else{
                        System.out.println("Ingrese valor a insertar");
                        x=sc.nextInt();
                        csimple.Encolar(x);
                    }break;
                case 2://Desencolar
                    if(csimple.ColaVacia()){
                        System.out.println("La cola esta vacia");
                    }else{
                        x=csimple.Desencolar();
                        System.out.println("El elemento sacado es: "+x);
                    }break;
                case 3: //Mostrar Frente
                    if(csimple.ColaVacia()){
                        System.out.println("La cola esta vacia");
                    }else{
                        x=csimple.MostrarFrente();
                        System.out.println("El elemento en el frente es: "+x);
                    }break;
                case 4://Mostrar Cola
                    if(csimple.ColaVacia()){
                        System.out.println("La cola esta vacia");
                    }else{
                        csimple.MostrarCola();
                    }break;
                case 5:
                    if(csimple.ColaVacia()){
                        System.out.println("Cola vacia");
                    }else{
                        int [] cSimple = csimple.getcSimple();                        
                        System.out.print("[");
                        for(int i=csimple.getFrente();i<csimple.getFinal();i++){
                            System.out.print(cSimple[i]);
                            if(i<csimple.getFinal()-1){
                                System.out.print(", ");
                            }
                        }
                        System.out.println("]");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo...");
                break;

                 default: 
                 System.out.println("Opcion no valida");   

            }
        }
    }

    public static void main(String[] args) {
        menu();
    }
}