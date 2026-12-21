/*
Implementación de una cola con datos abstractos
 */
package Unidad_4_Colas.Colas_TDA.Colas_2_TDA;
import java.util.*;

public class A25630177_csimple2{
    public static void menu(){
        Csimple csimple=new Csimple();
        Scanner sc=new Scanner(System.in);
        int op=0;
        Contacto x;
        while(op!=6){
            System.out.println("1.Encolar  2.Desencolar  3.Mostrar Frente  4.Mostrar Cola  5.Mostrar Cola Local  6.Salir");
            op=sc.nextInt();
            sc.nextLine();
            switch(op){
                case 1: //Encolar
                    if(csimple.ColaLlena()){
                        System.out.println("La cola esta llena");
                    }else{
                        System.out.println("Ingrese ID");
                        int id=sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese nombre");
                        String nom=sc.nextLine();
                        System.out.println("Ingrese telefono");
                        String tel=sc.nextLine();
                        System.out.println("Ingrese email");
                        String email=sc.nextLine();
                        System.out.println("Ingrese direccion");
                        String dir=sc.nextLine();
                        csimple.Encolar(new Contacto(id,nom,tel,email,dir));
                    }break;
                case 2://Desencolar
                    if(csimple.ColaVacia()){
                        System.out.println("La cola esta vacia");
                    }else{
                        x=csimple.Desencolar();
                        System.out.println("El elemento sacado es:");
                        csimple.MostrarContacto(x);
                    }break;
                case 3: //Mostrar Frente
                    if(csimple.ColaVacia()){
                        System.out.println("La cola esta vacia");
                    }else{
                        x=csimple.MostrarFrente();
                        System.out.println("El elemento en el frente es:");
                        csimple.MostrarContacto(x);
                    }break;
                case 4://Mostrar Cola
                    if(csimple.ColaVacia()){
                        System.out.println("La cola esta vacia");
                    }else{
                        csimple.MostrarCola();
                    }break;
                case 5://Mostrar Cola Local
                    if(csimple.ColaVacia()){
                        System.out.println("Cola vacia");
                    }else{
                        Contacto[] cSimple = csimple.getcSimple();
                        for(int i=csimple.getFrente();i<csimple.getFinal();i++){
                            System.out.println("ID: "+cSimple[i].GetID()+" | Nombre: "+cSimple[i].GetNOM()+" | Tel: "+cSimple[i].GetTEL()+" | Email: "+cSimple[i].GetEMAIL()+" | Direccion: "+cSimple[i].GetDIRECCION());
                        }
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
