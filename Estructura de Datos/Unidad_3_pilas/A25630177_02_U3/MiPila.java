package Unidad_3_pilas.A25630177_02_U3;

public class MiPila {
    private int Tmax =10;
    private int[] pila = new int[Tmax];
    private int cima = 0;


    public int getTmax() {
        return Tmax;
    }
    public void setTmax(int tmax) {
        Tmax = tmax;
    }
    public int[] getPila() {
        return pila;
    }
    public void setPila(int[] pila) {
        this.pila = pila;
    }
    public int getCima() {
        return cima;
    }
    public void setCima(int cima) {
        this.cima = cima;
    }

    public void Meter(int x){
        pila[cima]=x;
        cima++;
    }

    public int Sacar(){
        cima--;
        return pila[cima];
    }

    public MiPila(){
        cima=0;
    }

    public int MostrarCima(){
        return pila[cima-1];
    }

    public int TamPila(){
        return cima;
    }

    public void MostrarPila(){
        System.out.println("\\[");
        for(int j=0; j<cima; j++){
            System.out.println(pila[j]);
            if(j<cima-1){
                System.out.println("");
            }
        }
        System.out.println("\\]");
    }

    public boolean PilaVacia(){
        /* 
        if(cima==0){
            return true;
        }else{
            return false;
        }
        */
       return cima==0;
    }

    public boolean PilaLlena(){
        return cima==Tmax;
    }
}
