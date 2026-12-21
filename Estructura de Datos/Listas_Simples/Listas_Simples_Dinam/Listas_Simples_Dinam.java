package Listas_Simples.Listas_Simples_Dinam;

import java.util.Scanner;

public class Listas_Simples_Dinam {
    public static void main(String[] args) {

        Mi_TDA Lsimple = new Mi_TDA();

        Scanner sc = new Scanner(System.in);

        int op=0;

        while (op != 5) {
            System.out.println("1.Agregar 2.Eliminar "+"3.Buscar 4.Recorrido 5.Salir");
            op=sc.nextInt();

            switch(op){
                case 1:
                    System.out.println("Agregar a la lista");
                    if(Lsimple.listaLlena()){
                        System.out.println("Lista llena");
                    }else{
                        Mi_TDA nuevo = new Mi_TDA();
                        System.out.println("Elemento a insertar");
                        nuevo.setInfo(sc.nextInt());
                        Lsimple.Insertar(nuevo);
                    }
                break;
                case 2:
                    System.out.println("Eliminar de la lista");
                    if(Lsimple.listaVacia()){
                        System.out.println("");
                    }
                break;
                case 3:
                    System.out.println("Buscar en la lista");
                    System.out.println("Elemento a Buscar:");
                    int EB = sc.nextInt();
                    Mi_TDA Nodo = Lsimple.Buscar(EB);

                    if(Nodo == null){
                        System.out.println("No se encuentra");
                    }else{
                        System.out.println(EB + ": Si esta en la lista");
                    }
                break;
                case 4:
                    System.out.println("Recorrido de la lista");
                    Lsimple.recorrido();
                break;
            }
        
        }
    }
}
