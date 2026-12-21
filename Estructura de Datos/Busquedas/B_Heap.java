package Busquedas;

public class B_Heap {

    private int[] monticulo;
    private int tam;

    public B_Heap() {
        monticulo = new int[10];
        tam = 0;
    }

    public boolean estaVacio() {
        return tam == 0;
    }

    public int getTam() {
        return tam;
    }

    public void insertar(int valor) {
        if (tam == monticulo.length) {
            crecer();
        }
        monticulo[tam] = valor;
        subir(tam);
        tam++;
    }

    public int verMax() {
        if (estaVacio()) {
            throw new IllegalStateException("El monticulo esta vacio");
        }
        return monticulo[0];
    }

    public int eliminarMax() {
        if (estaVacio()) {
            throw new IllegalStateException("El monticulo esta vacio");
        }
        int max = monticulo[0];
        tam--;
        monticulo[0] = monticulo[tam];
        bajar(0);
        return max;
    }

    public int[] HeapSort(int[] numeros) {
        int n = numeros.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            ajustarMax(numeros, n, i);
        }
        for (int i = n - 1; i > 0; i--) {
            int aux = numeros[0];
            numeros[0] = numeros[i];
            numeros[i] = aux;
            ajustarMax(numeros, i, 0);
        }
        return numeros;
    }

    public int[] HeapSortDescendente(int[] numeros) {
        int n = numeros.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            ajustarMin(numeros, n, i);
        }
        for (int i = n - 1; i > 0; i--) {
            int aux = numeros[0];
            numeros[0] = numeros[i];
            numeros[i] = aux;
            ajustarMin(numeros, i, 0);
        }
        return numeros;
    }

    private void crecer() {
        int[] nuevo = new int[monticulo.length * 2];
        for (int i = 0; i < monticulo.length; i++) {
            nuevo[i] = monticulo[i];
        }
        monticulo = nuevo;
    }

    private void subir(int i) {
        while (i > 0) {
            int padre = (i - 1) / 2;
            if (monticulo[i] <= monticulo[padre]) {
                break;
            }
            intercambiar(i, padre);
            i = padre;
        }
    }

    private void bajar(int i) {
        while (true) {
            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            int mayor = i;

            if (izq < tam && monticulo[izq] > monticulo[mayor]) {
                mayor = izq;
            }
            if (der < tam && monticulo[der] > monticulo[mayor]) {
                mayor = der;
            }
            if (mayor == i) {
                break;
            }
            intercambiar(i, mayor);
            i = mayor;
        }
    }

    private void intercambiar(int a, int b) {
        int aux = monticulo[a];
        monticulo[a] = monticulo[b];
        monticulo[b] = aux;
    }

    private void ajustarMax(int[] arreglo, int n, int raiz) {
        int mayor = raiz;
        int izq = 2 * raiz + 1;
        int der = 2 * raiz + 2;

        if (izq < n && arreglo[izq] > arreglo[mayor]) {
            mayor = izq;
        }
        if (der < n && arreglo[der] > arreglo[mayor]) {
            mayor = der;
        }
        if (mayor != raiz) {
            int aux = arreglo[raiz];
            arreglo[raiz] = arreglo[mayor];
            arreglo[mayor] = aux;
            ajustarMax(arreglo, n, mayor);
        }
    }

    private void ajustarMin(int[] arreglo, int n, int raiz) {
        int menor = raiz;
        int izq = 2 * raiz + 1;
        int der = 2 * raiz + 2;

        if (izq < n && arreglo[izq] < arreglo[menor]) {
            menor = izq;
        }
        if (der < n && arreglo[der] < arreglo[menor]) {
            menor = der;
        }
        if (menor != raiz) {
            int aux = arreglo[raiz];
            arreglo[raiz] = arreglo[menor];
            arreglo[menor] = aux;
            ajustarMin(arreglo, n, menor);
        }
    }
}
