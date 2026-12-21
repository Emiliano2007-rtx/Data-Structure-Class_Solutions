package Unidad_3_pilas.PILA_TDA;

import java.util.*;

public class pila_TDA {

    static MiPila pila = new MiPila();

    static Scanner sc = new Scanner(System.in);

    public static void menu() {

        int op = 0;

        while (op != 6) {

            System.out.println("1. Meter 2. Sacar 3. Mostrar Cima 4. Mostrar Pila 5. Mostrar pila local 6. Salir");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:

                    if (pila.PilaLlena()) {

                        System.out.println("Pila llena");

                    } else {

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

                        Contacto contacto = new Contacto(id, nom, tel, email, direccion);

                        pila.Meter(contacto);
                    }

                    break;

                case 2:

                    if (pila.PilaVacia()) {

                        System.out.println("Pila Vacia");

                    } else {

                        Contacto contacto = pila.Sacar();

                        System.out.println("El contacto eliminado es:");
                        System.out.println("ID: " + contacto.GetID());
                        System.out.println("Nombre: " + contacto.GetNOM());
                        System.out.println("Teléfono: " + contacto.GetTEL());
                        System.out.println("Email: " + contacto.GetEMAIL());
                        System.out.println("Dirección: " + contacto.GetDIRECCION());
                    }

                    break;

                case 3:

                    if (pila.PilaVacia()) {

                        System.out.println("Pila Vacia");

                    } else {

                        Contacto contacto = pila.MostrarCima();

                        System.out.println("El contacto de la cima es:");
                        System.out.println("ID: " + contacto.GetID());
                        System.out.println("Nombre: " + contacto.GetNOM());
                        System.out.println("Teléfono: " + contacto.GetTEL());
                        System.out.println("Email: " + contacto.GetEMAIL());
                        System.out.println("Dirección: " + contacto.GetDIRECCION());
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

                    if (pila.PilaVacia()) {

                        System.out.println("Pila Vacia");

                    } else {

                        Contacto[] arr = pila.getPila();

                        System.out.println("Los elementos de la pila son:");

                        for (int j = 0; j < pila.getCima(); j++) {

                            System.out.println("ID: " + arr[j].GetID());
                            System.out.println("Nombre: " + arr[j].GetNOM());
                            System.out.println("Teléfono: " + arr[j].GetTEL());
                            System.out.println("Email: " + arr[j].GetEMAIL());
                            System.out.println("Dirección: " + arr[j].GetDIRECCION());

                            if (j < pila.getCima() - 1) {
                                System.out.println();
                            }
                        }
                    }

                    break;

                case 6:
                    System.out.println("Saliendo");
                    break;

                default:
                    System.out.println("Opcino no valida");
            }
        }
    }

    public static void main(String[] args) {
        menu();
    }
}
