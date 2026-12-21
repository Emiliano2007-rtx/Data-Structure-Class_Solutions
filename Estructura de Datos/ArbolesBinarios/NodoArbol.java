public class NodoArbol {

    private int ID = 0;
    private String NOM = "";
    private String TEL = "";
    private String EMAIL = "";
    private String DIRECCION = "";

    private NodoArbol SIGUIENTE;
    private NodoArbol ANTERIOR;

    public NodoArbol(int ID, String NOM, String TEL, String EMAIL, String DIRECCION, NodoArbol SIGUIENTE, NodoArbol ANTERIOR) {
        this.ID = ID;
        this.NOM = NOM;
        this.TEL = TEL;
        this.EMAIL = EMAIL;
        this.DIRECCION = DIRECCION;
        this.SIGUIENTE = SIGUIENTE;
        this.ANTERIOR = ANTERIOR;
    }

    public int getID() { return ID; }
    public void setID(int ID) { this.ID = ID; }

    public String getNOM() { return NOM; }
    public void setNOM(String NOM) { this.NOM = NOM; }

    public String getTEL() { return TEL; }
    public void setTEL(String TEL) { this.TEL = TEL; }

    public String getEMAIL() { return EMAIL; }
    public void setEMAIL(String EMAIL) { this.EMAIL = EMAIL; }

    public String getDIRECCION() { return DIRECCION; }
    public void setDIRECCION(String DIRECCION) { this.DIRECCION = DIRECCION; }

    public NodoArbol getSIGUIENTE() { return SIGUIENTE; }
    public void setSIGUIENTE(NodoArbol SIGUIENTE) { this.SIGUIENTE = SIGUIENTE; }

    public NodoArbol getANTERIOR() { return ANTERIOR; }
    public void setANTERIOR(NodoArbol ANTERIOR) { this.ANTERIOR = ANTERIOR; }

    public NodoArbol getIZQUIERDO() { return ANTERIOR; }
    public void setIZQUIERDO(NodoArbol izquierdo) { this.ANTERIOR = izquierdo; }

    public NodoArbol getDERECHO() { return SIGUIENTE; }
    public void setDERECHO(NodoArbol derecho) { this.SIGUIENTE = derecho; }

    @Override
    public String toString() {
        return "ID: " + ID + " | NOM: " + NOM + " | TEL: " + TEL + " | EMAIL: " + EMAIL + " | DIR: " + DIRECCION;
    }
}
