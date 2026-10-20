package Unidad1_listas_enlazadas.A25630177_02;

//Tipo de dato contacto definido por el usuario
public class Contacto {
    private int ID;
    private String NOM;
    private String TEL;
    private String EMAIL;
    private String DIRECCION;
    private Contacto SIGUIENTE;


   // Setters 

    public void SetID(int ID){
        this.ID = ID;
    }

    public void SetNOM(String NOM){
        this.NOM = NOM;
    }

    public void SetTEL(String TEL){
        this.TEL = TEL;
    }

    public void SetEMAIL(String EMAIL){
        this.EMAIL=EMAIL;
    }

    public void SetDIRECCION(String DIRECCION){
        this.DIRECCION=DIRECCION;
    }

    public void SetSIGUIENTE(Contacto SIGUIENTE){
        this.SIGUIENTE=SIGUIENTE;
    }

    // Getters

    public int GetID(){
        return ID;
    }

    public String GetNOM(){
        return NOM;
    }

    public String GetTEL(){
        return TEL;
    }

    public String GetEMAIL(){
        return EMAIL;
    }

    public String GetDIRECCION(){
        return DIRECCION;
    }

    public Contacto GetSIGUIENTE(){
        return SIGUIENTE;
    }

    public Contacto(int ID, String NOM, String TEL, String EMAIL, String DIRECCION, Contacto SIGUIENTE){
        this.ID=ID;
        this.NOM=NOM;
        this.TEL=TEL;
        this.EMAIL=EMAIL;
        this.DIRECCION=DIRECCION;
        this.SIGUIENTE=SIGUIENTE;
    }
}
