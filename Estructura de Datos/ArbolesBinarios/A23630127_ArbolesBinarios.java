import java.util.Scanner;

public class A23630127_ArbolesBinarios {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolBinario arbolin = new ArbolBinario();
        int opcion = 0;

        do {
            System.out.println("\n");
            System.out.println("1. Agregar un Nodo");
            System.out.println("2. Recorrer el Árbol InOrden");
            System.out.println("3. Recorrer el Árbol Pre-Orden");
            System.out.println("4. Recorrer el Árbol Post-Orden");
            System.out.println("5. Buscar un Nodo en el Árbol");
            System.out.println("6. Eliminar un Nodo del Árbol");
            System.out.println("7. Salir");
            System.out.print("Elige Una Opción ");

            if (!sc.hasNextLine()) break;
            String ent = sc.nextLine();

            try {
                opcion = Integer.parseInt(ent.trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Nombre: ");
                        String nom = sc.nextLine();
                        System.out.print("Teléfono: ");
                        String tel = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Dirección: ");
                        String dir = sc.nextLine();
                        arbolin.agregarNodo(id, nom, tel, email, dir);
                        System.out.println("Nodo agregado correctamente.");
                        break;

                    case 2:
                        if (arbolin.Vacio()) {
                            System.out.println("El árbol está vacío.");
                        } else {
                            System.out.println("Recorrido InOrden:\n");
                            System.out.print(arbolin.inOrden(arbolin.raiz));
                        }
                        break;

                    case 3:
                        if (arbolin.Vacio()) {
                            System.out.println("El árbol está vacío.");
                        } else {
                            System.out.println("Recorrido PreOrden:\n");
                            System.out.print(arbolin.preOrden(arbolin.raiz));
                        }
                        break;

                    case 4:
                        if (arbolin.Vacio()) {
                            System.out.println("El árbol está vacío.");
                        } else {
                            System.out.println("Recorrido PostOrden:\n");
                            System.out.print(arbolin.postOrden(arbolin.raiz));
                        }
                        break;

                    case 5:
                        if (arbolin.Vacio()) {
                            System.out.println("El árbol está vacío.");
                        } else {
                            System.out.print("ID a buscar: ");
                            int idBuscar = Integer.parseInt(sc.nextLine().trim());
                            NodoArbol encontrado = arbolin.buscar(idBuscar);
                            if (encontrado != null) {
                                System.out.println("Nodo encontrado:\n");
                                System.out.println(encontrado.toString());
                            } else {
                                System.out.println("Nodo no encontrado.");
                            }
                        }
                        break;

                    case 6:
                        if (arbolin.Vacio()) {
                            System.out.println("El árbol está vacío.");
                        } else {
                            System.out.print("ID a eliminar: ");
                            int idEliminar = Integer.parseInt(sc.nextLine().trim());
                            if (arbolin.eliminar(idEliminar)) {
                                System.out.println("Nodo eliminado correctamente.");
                            } else {
                                System.out.println("Nodo no encontrado.");
                            }
                        }
                        break;

                    case 7:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error al ingresar los datos.");
            }

        } while (opcion != 7);

        sc.close();
    }
}
