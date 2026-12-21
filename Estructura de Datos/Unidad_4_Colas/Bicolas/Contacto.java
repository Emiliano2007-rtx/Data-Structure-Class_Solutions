package Unidad_4_Colas.Bicolas;

public class Contacto {
    private int ID;
    private String NOM;
    private String TEL;
    private String EMAIL;
    private String DIRECCION;
    private Contacto SIGUIENTE;
    private Contacto ANTERIOR;

    public Contacto() {
    }

    public Contacto(int ID, String NOM, String TEL, String EMAIL, String DIRECCION, Contacto SIGUIENTE) {
        this.ID = ID;
        this.NOM = NOM;
        this.TEL = TEL;
        this.EMAIL = EMAIL;
        this.DIRECCION = DIRECCION;
        this.SIGUIENTE = SIGUIENTE;
        this.ANTERIOR = null;
    }

    public Contacto(int ID, String NOM, String TEL, String EMAIL, String DIRECCION, Contacto SIGUIENTE, Contacto ANTERIOR) {
        this.ID = ID;
        this.NOM = NOM;
        this.TEL = TEL;
        this.EMAIL = EMAIL;
        this.DIRECCION = DIRECCION;
        this.SIGUIENTE = SIGUIENTE;
        this.ANTERIOR = ANTERIOR;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getNOM() {
        return NOM;
    }

    public void setNOM(String NOM) {
        this.NOM = NOM;
    }

    public String getTEL() {
        return TEL;
    }

    public void setTEL(String TEL) {
        this.TEL = TEL;
    }

    public String getEMAIL() {
        return EMAIL;
    }

    public void setEMAIL(String EMAIL) {
        this.EMAIL = EMAIL;
    }

    public String getDIRECCION() {
        return DIRECCION;
    }

    public void setDIRECCION(String DIRECCION) {
        this.DIRECCION = DIRECCION;
    }

    public Contacto getSIGUIENTE() {
        return SIGUIENTE;
    }

    public void setSIGUIENTE(Contacto SIGUIENTE) {
        this.SIGUIENTE = SIGUIENTE;
    }

    public Contacto getANTERIOR() {
        return ANTERIOR;
    }

    public void setANTERIOR(Contacto ANTERIOR) {
        this.ANTERIOR = ANTERIOR;
    }
}
