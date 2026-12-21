package Unidad_4_Colas.Colas_Circulares;

import java.util.*;

public class A_25630177 {
    public static void menu() {
        Ccircular csimple = new Ccircular();
        Scanner sc = new Scanner(System.in);
        int op = 0;
        while (op != 6) {
            System.out.println("1.Encolar  2.Desencolar  3.Mostrar Frente  4.Mostrar Cola  5.Mostrar Cola Local  6.Salir");
            op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    System.out.println("Ingrese ID");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Ingrese nombre");
                    String nom = sc.nextLine();
                    System.out.println("Ingrese telefono");
                    String tel = sc.nextLine();
                    System.out.println("Ingrese correo");
                    String email = sc.nextLine();
                    System.out.println("Ingrese direccion");
                    String direccion = sc.nextLine();
                    csimple.Encolar(new Contacto(id, nom, tel, email, direccion, null));
                    break;
                case 2:
                    if (csimple.ColaVacia()) {
                        System.out.println("La cola esta vacia");
                    } else {
                        Contacto x = csimple.Desencolar();
                        System.out.println("El contacto sacado es: " + x.GetNOM());
                    }
                    break;
                case 3:
                    if (csimple.ColaVacia()) {
                        System.out.println("La cola esta vacia");
                    } else {
                        mostrarContacto(csimple.MostrarFrente());
                    }
                    break;
                case 4:
                    if (csimple.ColaVacia()) {
                        System.out.println("La cola esta vacia");
                    } else {
                        csimple.MostrarCola();
                    }
                    break;
                case 5:
                    if (csimple.ColaVacia()) {
                        System.out.println("cola vacia");
                    } else {
                        Contacto posi = csimple.getFrente();
                        System.out.print("[");
                        do {
                            System.out.print(posi.GetID() + "-" + posi.GetNOM() + "-" + posi.GetTEL() + "-" + posi.GetEMAIL() + "-" + posi.GetDIRECCION());
                            posi = posi.GetSIGUIENTE();
                            if (posi != csimple.getFrente()) {
                                System.out.print(", ");
                            }
                        } while (posi != csimple.getFrente());
                        System.out.println("]");
                    }
                    break;
                case 6:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    private static void mostrarContacto(Contacto x) {
        System.out.println("ID: " + x.GetID());
        System.out.println("Nombre: " + x.GetNOM());
        System.out.println("Telefono: " + x.GetTEL());
        System.out.println("Correo: " + x.GetEMAIL());
        System.out.println("Direccion: " + x.GetDIRECCION());
    }

    public static void main(String[] args) {
        menu();
    }
}
