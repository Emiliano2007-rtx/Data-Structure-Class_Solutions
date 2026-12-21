package Listas_Simples.Listas_Simples_Dinam;

public class Mi_TDA {
    int Info = 0;
    Mi_TDA Sig=null;
    Mi_TDA Inicio=null;
    int contador = 0;
    int Tmax = 5;

    public int getInfo() {
        return Info;
    }
    public void setInfo(int info) {
        Info = info;
    }
    public Mi_TDA getSig() {
        return Sig;
    }
    public void setSig(Mi_TDA sig) {
        Sig = sig;
    }
    public Mi_TDA getInicio() {
        return Inicio;
    }
    public void setInicio(Mi_TDA inicio) {
        Inicio = inicio;
    }
    public int getContador() {
        return contador;
    }
    public void setContador(int contador) {
        this.contador = contador;
    }
    public int getTmax() {
        return Tmax;
    }
    public void setTmax(int tmax) {
        Tmax = tmax;
    }

    public boolean listaVacia(){
        return Inicio==null;
    }

    public boolean listaLlena(){
        return contador==Tmax;
    }

    public Mi_TDA Buscar(int EB){
        Mi_TDA posi = Inicio;
        Mi_TDA ant = posi;

        while (posi!=null) {
            if(EB!=-1){
                if(posi.getInfo()==EB){
                    return ant;
                }
            }
            ant=posi;
            posi=posi.getSig();
            contador++;
        }
        return ant;
    }

    public void Insertar(Mi_TDA nuevo){
        if(listaVacia()){
            Inicio=nuevo;
        }else{
            Mi_TDA posi = Buscar(-1);
            posi.setSig(nuevo);
        }
    }

    public void recorrido(){
        Mi_TDA posi = Inicio;
        while (posi!=null) {
            System.out.println(posi.getInfo());
            posi=posi.getSig();
        }
    }

    public void Eliminar(int EE){
        Mi_TDA posi = Buscar(EE);
        if(posi == null && EE != Inicio.getInfo()){
            System.out.println("NO se encuentra");
        }else{
            if(EE == Inicio.getInfo()){
                Inicio=Inicio.getSig();
            }else{
                posi.setSig(posi.getSig().getSig());
            }
            contador--;
        }
    }
}

