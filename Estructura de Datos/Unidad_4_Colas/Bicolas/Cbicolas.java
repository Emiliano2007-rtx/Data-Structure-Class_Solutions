package Unidad_4_Colas.Bicolas;

public class Cbicolas {
    private Contacto Frente;
    private Contacto Final;
    private int Tam;

    public Cbicolas() {
        Frente = null;
        Final = null;
        Tam = 0;
    }

    public boolean ColaVacia() {
        return Frente == null;
    }

    public int getTam() {
        return Tam;
    }

    public Contacto EncolarFinal(int ID, String NOM, String TEL, String EMAIL, String DIRECCION) {
        Contacto X = new Contacto(ID, NOM, TEL, EMAIL, DIRECCION, null, null);
        if (ColaVacia()) {
            Frente = X;
            Final = X;
        } else {
            Final.setSIGUIENTE(X);
            X.setANTERIOR(Final);
            Final = X;
        }
        Tam++;
        return X;
    }

    public Contacto EncolarFrente(int ID, String NOM, String TEL, String EMAIL, String DIRECCION) {
        Contacto X = new Contacto(ID, NOM, TEL, EMAIL, DIRECCION, null, null);
        if (ColaVacia()) {
            Frente = X;
            Final = X;
        } else {
            X.setSIGUIENTE(Frente);
            Frente.setANTERIOR(X);
            Frente = X;
        }
        Tam++;
        return X;
    }

    public Contacto DesencolarFrente() {
        if (ColaVacia()) {
            System.out.println("Vacia");
            return null;
        }
        Contacto X = Frente;
        Frente = Frente.getSIGUIENTE();
        if (Frente == null) {
            Final = null;
        } else {
            Frente.setANTERIOR(null);
        }
        X.setSIGUIENTE(null);
        Tam--;
        return X;
    }

    public Contacto DesencolarFinal() {
        if (ColaVacia()) {
            System.out.println("Vacia");
            return null;
        }
        Contacto X = Final;
        Final = Final.getANTERIOR();
        if (Final == null) {
            Frente = null;
        } else {
            Final.setSIGUIENTE(null);
        }
        X.setANTERIOR(null);
        Tam--;
        return X;
    }

    public Contacto MostrarFrente() {
        if (ColaVacia()) {
            System.out.println("Vacia");
            return null;
        }
        return Frente;
    }

    public Contacto MostrarFinal() {
        if (ColaVacia()) {
            System.out.println("Vacia");
            return null;
        }
        return Final;
    }

    public void MostrarCola() {
        if (ColaVacia()) {
            System.out.println("Vacia");
            return;
        }
        Contacto aux = Frente;
        while (aux != null) {
            imprimirContacto(aux);
            aux = aux.getSIGUIENTE();
        }
    }

    public Contacto BuscarDesdeFrente(String tel) {
        Contacto aux = Frente;
        while (aux != null) {
            if (aux.getTEL().equals(tel)) {
                return aux;
            }
            aux = aux.getSIGUIENTE();
        }
        return null;
    }

    public Contacto BuscarDesdeFinal(String tel) {
        Contacto aux = Final;
        while (aux != null) {
            if (aux.getTEL().equals(tel)) {
                return aux;
            }
            aux = aux.getANTERIOR();
        }
        return null;
    }

    public static void imprimirContacto(Contacto con) {
        if (con == null) {
            System.out.println("Nulo");
            return;
        }
        System.out.println(con.getID() + "-" + con.getNOM() + "-" + con.getTEL() + "-" + con.getEMAIL() + "-" + con.getDIRECCION());
    }
}
