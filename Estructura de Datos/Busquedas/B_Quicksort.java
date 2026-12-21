package Busquedas;

public class B_Quicksort {

   
    public int[] Quicksort(int[] Numeros) {
        qs(Numeros, 0, Numeros.length - 1);
        return Numeros;
    }

    private void qs(int[] Numeros, int inf, int sup) {
        int izq, der, mitad, x;

        izq = inf;
        der = sup;
        mitad = Numeros[(izq + der) / 2]; 

        do {
            while (Numeros[izq] < mitad && izq < sup) {
                izq++;
            }
            while (mitad < Numeros[der] && der > inf) {
                der--;
            }
            if (izq <= der) {
                x = Numeros[izq];
                Numeros[izq] = Numeros[der];
                Numeros[der] = x;
                izq++;
                der--;
            }
        } while (izq <= der);

        if (inf < der) {
            qs(Numeros, inf, der);
        }
        if (izq < sup) {
            qs(Numeros, izq, sup);
        }
    }
}