package Unidad_3_pilas.PILA_TDA;

public class MiPila {

    private int Tmax = 10;
    private Contacto[] pila = new Contacto[Tmax];
    private int cima = 0;

    public int getTmax() {
        return Tmax;
    }

    public void setTmax(int tmax) {
        Tmax = tmax;
    }

    public Contacto[] getPila() {
        return pila;
    }

    public void setPila(Contacto[] pila) {
        this.pila = pila;
    }

    public int getCima() {
        return cima;
    }

    public void setCima(int cima) {
        this.cima = cima;
    }

    public void Meter(Contacto x) {
        pila[cima] = x;
        cima++;
    }

    public Contacto Sacar() {
        cima--;
        return pila[cima];
    }

    public MiPila() {
        cima = 0;
    }

    public Contacto MostrarCima() {
        return pila[cima - 1];
    }

    public int TamPila() {
        return cima;
    }

    public void MostrarPila() {
        System.out.println("[");

        for (int j = 0; j < cima; j++) {
            System.out.println("ID: " + pila[j].GetID());
            System.out.println("Nombre: " + pila[j].GetNOM());
            System.out.println("Teléfono: " + pila[j].GetTEL());
            System.out.println("Email: " + pila[j].GetEMAIL());
            System.out.println("Dirección: " + pila[j].GetDIRECCION());

            if (j < cima - 1) {
                System.out.println("");
            }
        }

        System.out.println("]");
    }

    public boolean PilaVacia() {
        return cima == 0;
    }

    public boolean PilaLlena() {
        return cima == Tmax;
    }
}