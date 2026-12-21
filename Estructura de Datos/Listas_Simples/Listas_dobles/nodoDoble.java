package Listas_Simples.Listas_dobles;

public class nodoDoble {
    nodoDoble Inicio = null;
    nodoDoble ant;
    int info;
    nodoDoble sig;
    nodoDoble Final;

    public nodoDoble getAnt() {
        return ant;
    }
    public void setAnt(nodoDoble ant) {
        this.ant = ant;
    }
    public int getInfo() {
        return info;
    }
    public void setInfo(int info) {
        this.info = info;
    }
    public nodoDoble getSig() {
        return sig;
    }
    public void setSig(nodoDoble sig) {
        this.sig = sig;
    }


    public nodoDoble(nodoDoble Inicio, nodoDoble ant, int info, nodoDoble sig, nodoDoble Final) {
        this.Inicio = Inicio;
        this.ant = ant;
        this.info = info;
        this.sig = sig;
        this.Final = Final;
    }

    public nodoDoble(){
        
    }

    public boolean listaVacia(){
        return Inicio == null;
    }


    public nodoDoble Buscar(int EE){
        nodoDoble posi = Inicio;
        nodoDoble ant = posi;
        
        while (posi!=null) {
            if(posi.getInfo() == EE){
                return ant;
            }
            ant = posi;
            posi = posi.getSig();
        }

        return ant;
    }
    
    public void InsertarInicio(nodoDoble EI){
            Inicio = EI;
            Inicio.setAnt(EI);
            Inicio = Inicio.getAnt();
    }

    public void InsertarFinal(nodoDoble EI){
        if(Inicio==null){
            Inicio = EI;
        }else{
            nodoDoble posi = Buscar(info);
            posi.setSig(EI);
        }
    }    

    public void MostrarLista(){
        nodoDoble posi = Inicio;
        while (posi!=null) {
            System.out.println(posi.getInfo());
            posi=posi.getSig();
        }
    }
        
        
        
    }
    

