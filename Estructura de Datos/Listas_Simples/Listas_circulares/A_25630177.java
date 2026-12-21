package Listas_Simples.Listas_circulares;

import java.util.Scanner;

public class A_25630177 {
    public static void main(String[] args) {
        
        LS_Circular LS = new LS_Circular();

        Scanner sc = new Scanner(System.in);

        int op=0;
        int dt;
        LS_Circular nuevo = new LS_Circular();

        while (op != 8) {
            System.out.println("1.Agregar x el inicio 2.Agregar x final "+"3.Eliminar 4.Buscar 5.Mostrar 6.Recorrer x la derecha 7.Recorrer x la izquierda 8.Salir");
            op=sc.nextInt();

            switch(op){

                case 1:
                    System.out.println("Agregar por el Inicio");
                    System.out.println("Elemento a insertar");
                    nuevo = new LS_Circular();
                    dt = sc.nextInt();
                    nuevo.setInfo(dt);
                    LS.InsertarIni(nuevo);
                break;

                case 2:
                    System.out.println("Agregar por el Final");
                    System.out.println("Elemento a insertar");
                    nuevo = new LS_Circular();
                    dt = sc.nextInt();
                    nuevo.setInfo(dt);
                    LS.InsertarFin(nuevo);
                break;

                case 3:
                    System.out.println("Eliminar de la lista");
                    if(LS.ListaVacia()){
                        System.out.println("Lista Vacia");
                    }else{
                        System.out.println("Ingresa el elemento que quieres elminar");
                        dt = sc.nextInt();
                        LS.Eliminar(dt);
                    }
                break;

                case 4:
                    System.out.println("Buscar en la lista");
                    System.out.println("Elemento a Buscar:");
                    dt = sc.nextInt();
                    LS_Circular Nodo = LS.BuscarE(dt);

                    if(Nodo.getInfo() != dt){
                        System.out.println("No se encuentra");
                    }else{
                        System.out.println(dt + ": Si esta en la lista");
                    }
                break;

                case 5:
                    System.out.println("Mostrar:");
                    LS.Mostrar();
                break;

                case 6:
                    System.out.println("Recorrer x la der");
                    System.out.println("Selecciona el elemento de referencia");
                    int er = sc.nextInt();
                    LS.RecorrerDer(er);
                break;

                case 7:
                    System.out.println("Recorrer x la izq");
                    System.out.println("Selecciona el elemento de referencia");
                    int ei = sc.nextInt();
                    LS.RecorrerIzq(ei);
                break;

                case 8:
                    System.out.println("Saliendo");
                break;

                default:
                    System.out.println("Opcion no valida");
                break;
            }

        }
    }
}
