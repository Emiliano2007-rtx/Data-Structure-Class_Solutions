package Busquedas;

public class B_Burbuja {
    public int[] Burbuja(int V[]){
        int Tmax = V.length;
        int aux = 0;

        for(int j=0; j<Tmax-1; j++){
            for(int k = j+1; k<Tmax; k++){
                if(V[k] < V[j]){
                    aux = V[k];
                    V[k] = V[j];
                    V[j] = aux;
                }
            }
        }
        return V;
    }
}
