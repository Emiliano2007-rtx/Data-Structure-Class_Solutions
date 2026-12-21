package Unidad_4_Colas.Colas_Circulares;

public class Ccircular {
    private Contacto Frente;
    private Contacto Final;

    public Ccircular() {
        Frente = null;
        Final = null;
    }

    public void setFrente(Contacto frente) {
        this.Frente = frente;
    }

    public void setFinal(Contacto Final) {
        this.Final = Final;
    }

    public Contacto getFrente() {
        return Frente;
    }

    public Contacto getFinal() {
        return Final;
    }

    public boolean ColaVacia() {
        return Frente == null;
    }

    public void Encolar(Contacto x) {
        if (ColaVacia()) {
            Frente = x;
        } else {
            Final.SetSIGUIENTE(x);
        }
        Final = x;
        Final.SetSIGUIENTE(Frente);
    }

    public Contacto Desencolar() {
        if (ColaVacia()) {
            return null;
        }

        Contacto x = Frente;

        if (Frente == Final) {
            Frente = null;
            Final = null;
        } else {
            Frente = Frente.GetSIGUIENTE();
            Final.SetSIGUIENTE(Frente);
        }

        x.SetSIGUIENTE(null);
        return x;
    }

    public Contacto MostrarFrente() {
        return Frente;
    }

    public void MostrarCola() {
        Contacto posi = Frente;

        System.out.print("[");

        do {
            System.out.print(posi.GetID() + "-" + posi.GetNOM() + "-" + posi.GetTEL() + "-" + posi.GetEMAIL() + "-" + posi.GetDIRECCION());
            posi = posi.GetSIGUIENTE();
            if (posi != Frente) {
                System.out.print(", ");
            }
        } while (posi != Frente);

        System.out.println("]");
    }
}
