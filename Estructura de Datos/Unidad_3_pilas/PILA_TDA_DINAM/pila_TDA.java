package Unidad_3_pilas.PILA_TDA_DINAM;

import java.util.*;

public class pila_TDA {

    static MiPila pila = new MiPila();

    static Scanner sc = new Scanner(System.in);

    public static void menu() {

        int op = 0;

        while (op != 5) {

            System.out.println("1. Meter 2. Sacar 3. Mostrar Cima 4. Mostrar Pila  5. Salir");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    System.out.println("Escriba el ID:");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Escriba el nombre:");
                    String nom = sc.nextLine();

                    System.out.println("Escriba el teléfono:");
                    String tel = sc.nextLine();

                    System.out.println("Escriba el email:");
                    String email = sc.nextLine();

                    System.out.println("Escriba la dirección:");
                    String direccion = sc.nextLine();

                    Contacto nuevo = new Contacto(id, nom, tel, email, direccion, null);

                    pila.Meter(nuevo);
                    break;

                case 2:
                    if (pila.PilaVacia()) {
                        System.out.println("Pila Vacia");
                    } else {
                        Contacto sacado = pila.Sacar();

                        System.out.println("El contacto eliminado es:");
                        System.out.println("ID: " + sacado.GetID());
                        System.out.println("Nombre: " + sacado.GetNOM());
                        System.out.println("Teléfono: " + sacado.GetTEL());
                        System.out.println("Email: " + sacado.GetEMAIL());
                        System.out.println("Dirección: " + sacado.GetDIRECCION());
                    }
                    break;

                case 3:
                    if (pila.PilaVacia()) {
                        System.out.println("Pila Vacia");
                    } else {
                        Contacto cima = pila.MostrarCima();

                        System.out.println("El contacto de la cima es:");
                        System.out.println("ID: " + cima.GetID());
                        System.out.println("Nombre: " + cima.GetNOM());
                        System.out.println("Teléfono: " + cima.GetTEL());
                        System.out.println("Email: " + cima.GetEMAIL());
                        System.out.println("Dirección: " + cima.GetDIRECCION());
                    }
                    break;

                case 4:
                    if (pila.PilaVacia()) {
                        System.out.println("Pila Vacia");
                    } else {
                        System.out.println("Los elementos de la pila son:");
                        pila.MostrarPila();
                    }
                    break;

                case 5:
                    System.out.println("Saliendo");
                    break;

                default:
                    System.out.println("Opcion no válida");
            }
        }
    }

    public static void main(String[] args) {
        menu();
    }
}