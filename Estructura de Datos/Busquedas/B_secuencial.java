package Busquedas;

public class B_secuencial {
    public boolean B_secuencial(int V[], int EB){
        int PTR = 0;
        while (PTR < V.length) {
            if(V[PTR]==EB){
                return  true;
            }else{
                 PTR ++;
            }
        }
        return false;
    }
}
