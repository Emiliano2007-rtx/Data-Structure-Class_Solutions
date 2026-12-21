package Listas_Simples.Listas_Simples_Estatica;

public class Mi_TDA {
    int Tmax = 5;
    int info;
    int Sig;
    int Inicio = -1;
    int Disp = 0;
    Mi_TDA LS [] = new Mi_TDA[Tmax];


    public int getTmax() {
        return Tmax;
    }
    public void setTmax(int tmax) {
        Tmax = tmax;
    }
    public int getInfo() {
        return info;
    }
    public void setInfo(int info) {
        this.info = info;
    }
    public int getSig() {
        return Sig;
    }
    public void setSig(int sig) {
        Sig = sig;
    }
    public int getInicio() {
        return Inicio;
    }
    public void setInicio(int inicio) {
        Inicio = inicio;
    }

    public Mi_TDA[] getLS() {
        return LS;
    }
    public void setLS(Mi_TDA[] lsimple) {
        LS = lsimple;
    }

    public int getDisp() {
        return Disp;
    }
    public void setDisp(int disp) {
        Disp = disp;
    }



    public void IniciaDisponible(){
        for(int j=0; j<Tmax; j++){
            LS[j].setSig(j+1);
        }
        LS[Tmax-1].setSig(-1);
        Disp=0;
    }

    public boolean ListaVacia(){
        return Inicio == -1;
    }

    public boolean ListaLlena(){
        return Disp == -1;
    }

    public void recorrido(){
        int posi = Inicio;
        while (posi!=-1) {
            System.out.println(LS[posi].getInfo());
            posi=LS[posi].getSig();
        }
    }


    public int Buscar(int EB){
        // Si EB = -1 Busca el ultimo
        // de lo contrario retorna el anterior a EB

        int posi = Inicio;
        int ant = posi;

        while (posi!=-1) {
            if(EB!=-1){
                if(LS[posi].getInfo()==EB){
                    return ant;
                }
            }
            ant=posi;
            posi=LS[posi].getSig();
        }
        if(EB==-1){
            return ant;
        }else{
            return posi;
        }
    }


    public void Insertar(int nuevo){
        LS[Inicio].setInfo(nuevo);
        if(ListaVacia()){
            Inicio=Disp;
        }else{
            int posi = Buscar(-1);
        }
        int antDisp = Disp;
        Disp = LS[Disp].getSig();
        LS[antDisp].setSig(-1);
    }

    public void eliminar(int EE){
        if(ListaVacia()){
            System.out.println("Lista vacia");
        }else{
            int posi = Buscar(EE);
            
        }
    }


    public Mi_TDA(){
        Tmax=5;
        Inicio=-1;
        Disp = 0;
    }

    
}
