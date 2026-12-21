package Listas_Simples.Listas_dobles;

import java.util.Scanner;

public class L_dobles {
    public static void main(String[] args) {
        
        nodoDoble LD = new nodoDoble();

        Scanner sc = new Scanner(System.in);

        int op=0;

        while (op != 5) {
            System.out.println("1.Agregar x el inicio 2.Agregar x final "+"3.Eliminar 4.Buscar 5.Recorrido x derecha 6.Recorrido x Izquierda 7.Salir");
            op=sc.nextInt();

            switch(op){
                case 1:
                    System.out.println("Agregar por el Inicio");
                    System.out.println("Elemento a insertar");
                    nodoDoble nv = new nodoDoble();
                    int EI = sc.nextInt();
                    nv.setInfo(EI);
                    LD.InsertarInicio(nv);
                    
                break;
                case 2:
                    System.out.println("Agregar por el Final");
                    System.out.println("Elemento a insertar");
                    nv = new nodoDoble();
                    EI = sc.nextInt();
                    nv.setInfo(EI);
                    LD.InsertarFinal(nv);

                    LD.MostrarLista();
                break;
            }
            /*    
                case 3:
                    System.out.println("Eliminar de la lista");
                    if(LD.listaVacia()){
                        System.out.println("");
                    }
                break;
                case 3:
                    System.out.println("Buscar en la lista");
                    System.out.println("Elemento a Buscar:");
                    int EB = sc.nextInt();
                    Mi_TDA Nodo = LD.Buscar(EB);

                    if(Nodo == null){
                        System.out.println("No se encuentra");
                    }else{
                        System.out.println(EB + ": Si esta en la lista");
                    }
                break;
                case 4:
                    System.out.println("Recorrido de la lista");
                    LD.recorrido();
                break;
            }

            */
        
        }

    }
}
