package Unidad_4_Colas.Colas_TDA.Colas_2_TDA;

public class Csimple{
    private int TMax=5;
    private Contacto[] csimple=new Contacto[TMax];
    private int Frente=0;
    private int Final=0;


    public void setFrente(int Frente){
        this.Frente=Frente;
    }
    public void setFinal(int Final){
        this.Final=Final;
    }
    public int getFrente(){
        return Frente;
    }
    public int getFinal(){
        return Final;
    }

    public Contacto[] getcSimple(){
        return csimple;
    }

    public Csimple(){
        Frente=0;
        Final=0;
    }
    public void Encolar(Contacto x){
        csimple[Final]=x;
        Final++;
    }
    public Contacto Desencolar(){
        Contacto x=csimple[Frente];
        for(int j=Frente;j<Final-1;j++){
            csimple[j]=csimple[j+1];
        }
        csimple[Final-1]=null;
        Final--;
        return x;
    }
    public Contacto MostrarFrente(){
        return csimple[Frente];
    }

    public void MostrarContacto(Contacto c){
        System.out.println("ID: "+c.GetID()+" | Nombre: "+c.GetNOM()+" | Tel: "+c.GetTEL()+" | Email: "+c.GetEMAIL()+" | Direccion: "+c.GetDIRECCION());
    }

    public void MostrarCola(){
        for(int i=Frente;i<Final;i++){
            MostrarContacto(csimple[i]);
        }
    }
    public boolean ColaVacia(){
        return Frente==Final;
    }
    public boolean ColaLlena(){
        return Final==TMax;
    }


}
