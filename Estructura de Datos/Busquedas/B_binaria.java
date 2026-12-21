package Busquedas;

public class B_binaria {
    public boolean B_binaria(int V[] , int EB){
        int li = 0;
        int ls = V.length - 1;

        while(li<=ls){
            int c = (li + ls)/2;
            if(V[c]==EB){
                return true;
            }
            if(EB < V[c]){
                ls = c-1;
            }else{
                li = c+1;
            }
        }
        return false;
    }
}
