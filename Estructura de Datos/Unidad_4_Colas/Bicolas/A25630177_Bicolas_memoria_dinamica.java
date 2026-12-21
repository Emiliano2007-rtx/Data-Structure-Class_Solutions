package Unidad_4_Colas.Bicolas;

import java.util.Scanner;

public class A25630177_Bicolas_memoria_dinamica {
    public static void menu() {
        Cbicolas bicola = new Cbicolas();
        Scanner sc = new Scanner(System.in);
        int op = 0;
        while (op != 12) {
            System.out.println("1.Inicializar  2.Encolar Frente  3.Encolar Final  4.Desencolar Frente  5.Desencolar Final  6.Modificar Frente");
            System.out.println("7.Modificar Final  8.Buscar Frente  9.Buscar Final  10.Mostrar Frente y Final  11.Mostrar Bicola  12.Salir");
            op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    System.out.println("Se borra todo, seguro? (s/n)");
                    String conf = sc.nextLine();
                    if (conf.equalsIgnoreCase("s")) {
                        bicola = new Cbicolas();
                        System.out.println("Listo");
                    } else {
                        System.out.println("Cancelado");
                    }
                    break;
                case 2:
                case 3:
                    System.out.println("ID");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Nombre");
                    String nom = sc.nextLine();
                    System.out.println("Telefono");
                    String tel = sc.nextLine();
                    System.out.println("Correo");
                    String email = sc.nextLine();
                    System.out.println("Direccion");
                    String direccion = sc.nextLine();
                    if (op == 2) {
                        bicola.EncolarFrente(id, nom, tel, email, direccion);
                    } else {
                        bicola.EncolarFinal(id, nom, tel, email, direccion);
                    }
                    break;
                case 4:
                    if (bicola.ColaVacia()) {
                        System.out.println("Vacia");
                    } else {
                        Contacto x = bicola.DesencolarFrente();
                        System.out.println("Sacado: " + x.getNOM());
                    }
                    break;
                case 5:
                    if (bicola.ColaVacia()) {
                        System.out.println("Vacia");
                    } else {
                        Contacto x = bicola.DesencolarFinal();
                        System.out.println("Sacado: " + x.getNOM());
                    }
                    break;
                case 6:
                case 7:
                    if (bicola.ColaVacia()) {
                        System.out.println("Vacia");
                    } else {
                        Contacto mod;
                        if (op == 6) {
                            mod = bicola.MostrarFrente();
                        } else {
                            mod = bicola.MostrarFinal();
                        }
                        mostrarContacto(mod);
                        System.out.println("Nuevo nombre");
                        String nNom = sc.nextLine();
                        if (!nNom.isEmpty()) {
                            mod.setNOM(nNom);
                        }
                        System.out.println("Nuevo telefono");
                        String nTel = sc.nextLine();
                        if (!nTel.isEmpty()) {
                            mod.setTEL(nTel);
                        }
                        System.out.println("Nuevo correo");
                        String nEmail = sc.nextLine();
                        if (!nEmail.isEmpty()) {
                            mod.setEMAIL(nEmail);
                        }
                        System.out.println("Nueva direccion");
                        String nDir = sc.nextLine();
                        if (!nDir.isEmpty()) {
                            mod.setDIRECCION(nDir);
                        }
                    }
                    break;
                case 8:
                case 9:
                    if (bicola.ColaVacia()) {
                        System.out.println("Vacia");
                    } else {
                        System.out.println("Telefono a buscar");
                        String telBuscar = sc.nextLine();
                        Contacto encontrado;
                        if (op == 8) {
                            encontrado = bicola.BuscarDesdeFrente(telBuscar);
                        } else {
                            encontrado = bicola.BuscarDesdeFinal(telBuscar);
                        }
                        if (encontrado == null) {
                            System.out.println("No esta");
                        } else {
                            mostrarContacto(encontrado);
                        }
                    }
                    break;
                case 10:
                    if (bicola.ColaVacia()) {
                        System.out.println("Vacia");
                    } else {
                        System.out.println("Frente");
                        mostrarContacto(bicola.MostrarFrente());
                        System.out.println("Final");
                        mostrarContacto(bicola.MostrarFinal());
                    }
                    break;
                case 11:
                    if (bicola.ColaVacia()) {
                        System.out.println("Vacia");
                    } else {
                        bicola.MostrarCola();
                        System.out.println("Total: " + bicola.getTam());
                    }
                    break;
                case 12:
                    System.out.println("Salendo");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    private static void mostrarContacto(Contacto x) {
        System.out.println("ID: " + x.getID());
        System.out.println("Nombre: " + x.getNOM());
        System.out.println("Tel: " + x.getTEL());
        System.out.println("Correo: " + x.getEMAIL());
        System.out.println("Direccion: " + x.getDIRECCION());
    }

    public static void main(String[] args) {
        menu();
    }
}
