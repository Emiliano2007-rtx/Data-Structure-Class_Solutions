package Busquedas;

import java.util.Scanner;

public class B_Busquedas {
    public static void main(String[] args) {
        B_binaria BB = new B_binaria();
        B_secuencial BS = new B_secuencial();
        B_Burbuja OB = new B_Burbuja();
        B_Quicksort QS = new B_Quicksort();
        B_Heap HP = new B_Heap();

        Scanner sc = new Scanner(System.in);

        int[] original = new int[10000];
        int EB;

        for (int j = 0; j < original.length; j++) {
            original[j] = (int) ((10000 * Math.random()) + 1);
        }

        System.out.println("Desordenado:");
        mostrarVector(original);

        // Se ordena una copia con cada metodo para poder comparar los tiempos
        int[] vBurbuja = original.clone();
        int[] vQuick = original.clone();
        int[] vHeap = original.clone();

        long ti = System.nanoTime();
        vBurbuja = OB.Burbuja(vBurbuja);
        long tBurbuja = System.nanoTime() - ti;

        ti = System.nanoTime();
        vQuick = QS.Quicksort(vQuick);
        long tQuick = System.nanoTime() - ti;

        ti = System.nanoTime();
        vHeap = HP.HeapSort(vHeap);
        long tHeap = System.nanoTime() - ti;

        System.out.println("Ordenado:");
        mostrarVector(vQuick);

        System.out.println("\nTiempos de ordenamiento:");
        System.out.println("  Bubble Sort : " + tBurbuja);
        System.out.println("  QuickSort   : " + tQuick);
        System.out.println("  HeapSort    : " + tHeap);

        if (!java.util.Arrays.equals(vBurbuja, vQuick) || !java.util.Arrays.equals(vHeap, vQuick)) {
            System.out.println("Aviso: los metodos no generaron el mismo orden.");
        }

        String op = "s";
        while (op.equalsIgnoreCase("s")) {
            System.out.println("\nElemento a buscar:");
            EB = sc.nextInt();

            long TI = System.nanoTime();
            boolean EBS = BS.B_secuencial(original, EB);
            long TBS = System.nanoTime() - TI;

            TI = System.nanoTime();
            boolean EBB = BB.B_binaria(vQuick, EB);
            long TBB = System.nanoTime() - TI;

            System.out.println("Secuencial: " + EB + (EBS ? " si se encuentra" : " no se encuentra"));
            System.out.println("Binaria: " + EB + (EBB ? " si se encuentra" : " no se encuentra"));

            System.out.println("\nTiempos de busqueda:");
            System.out.println("  Secuencial : " + TBS + " ns (" + (TBS / 1_000_000.0) + " ms)");
            System.out.println("  Binaria    : " + TBB + " ns (" + (TBB / 1_000_000.0) + " ms)");

            System.out.println("De nuevo? (s/n)");
            op = sc.next();
        }
    }

    
    // Muestra el vector completo, con 20 numeros por linea
    static void mostrarVector(int[] v) {
        for (int j = 0; j < v.length; j++) {
            System.out.print(v[j] + " ");
            if ((j + 1) % 20 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }
}
