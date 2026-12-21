package Unidad_4_Colas.Colas_dinam;


public class Csimple {
    private Contacto Frente;
    private Contacto Final;

    public Csimple() {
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
        x.SetSIGUIENTE(null);

        if (ColaVacia()) {
            Frente = x;
            Final = x;
        } else {
            Final.SetSIGUIENTE(x);
            Final = x;
        }
    }

    public Contacto Desencolar() {
        if (ColaVacia()) {
            return null;
        }

        Contacto x = Frente;
        Frente = Frente.GetSIGUIENTE();

        if (Frente == null) {
            Final = null;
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

        while (posi != null) {
            System.out.print(posi.GetID() + "-" + posi.GetNOM() + "-" + posi.GetTEL() + "-" + posi.GetEMAIL() + "-" + posi.GetDIRECCION());
            posi = posi.GetSIGUIENTE();

           System.out.println(",");
        }

        System.out.println("]");
    }
}