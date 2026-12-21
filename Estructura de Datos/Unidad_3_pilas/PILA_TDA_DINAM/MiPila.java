package Unidad_3_pilas.PILA_TDA_DINAM;

public class MiPila {

    private Contacto cima = null;

    public void MostrarPila() {
        if (PilaVacia()) {
            System.out.println("Pila vacia");
        } else {
            Contacto aux = cima;
            while (aux != null) {
                System.out.print(aux.GetID());
                System.out.print("\t" + aux.GetNOM());
                System.out.print("\t" + aux.GetTEL());
                System.out.print("\t" + aux.GetEMAIL());
                System.out.println("\t" + aux.GetDIRECCION());
                System.out.println("-------");
                aux = aux.GetSIGUIENTE();
            }
        }
    }

    public void Meter(Contacto nuevo) {
        nuevo.SetSIGUIENTE(cima);
        cima = nuevo;
    }

    public Contacto Sacar() {
        if (PilaVacia()) {
            return null;
        }
        Contacto aux = cima;
        cima = cima.GetSIGUIENTE();
        aux.SetSIGUIENTE(null);
        return aux;
    }

    public MiPila() {
        cima = null;
    }

    public Contacto MostrarCima() {
        return cima;
    }

    public boolean PilaVacia() {
        return cima == null;
    }
}