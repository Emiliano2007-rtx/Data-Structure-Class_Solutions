package Unidad_4_Colas.Colas_2;

public class Csimple{
    private int TMax=5;
    private int[] csimple=new int[TMax];
    private int Frente=0;
    private int Final=0;


    public void setFrente(int frente){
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

    public int[] getcSimple(){
        return csimple;
    }

    public Csimple(){
        Frente=0; 
        Final=0;
    }
    public void Encolar(int x){
        csimple[Final]=x;
        Final++;
    }
    public int Desencolar(){
        int x = csimple[Frente-1];
        for(int j = Frente; j<Final-1; j++){
            csimple[j] = csimple[j+1];
        }
        Final--;
        return x;
    }
    public int MostrarFrente(){
        return csimple[Frente];
    }

    public void MostrarCola(){
        System.out.print("[");
        for(int i=Frente;i<Final;i++){
            System.out.print(csimple[i]);
            if(i<Final-1){
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public boolean ColaVacia(){
        return Frente==Final;
    }
    public boolean ColaLlena(){
        return Final==TMax;
    }


}
