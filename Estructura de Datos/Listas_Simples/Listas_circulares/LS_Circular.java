package Listas_Simples.Listas_circulares;

public class LS_Circular {
    
    LS_Circular Ini = null;
    int info;
    LS_Circular sig;


    public int getInfo() {
        return info;
    }
    public void setInfo(int info) {
        this.info = info;
    }
    public LS_Circular getSig() {
        return sig;
    }
    public void setSig(LS_Circular sig) {
        this.sig = sig;
    }

    public LS_Circular getIni(){
        return Ini;
    }

    public LS_Circular(int info, LS_Circular sig) {
        this.info = info;
        this.sig = sig;
    }
    
    public LS_Circular() {
    }    


    public void InsertarIni(LS_Circular Dt){
        if(Ini==null){
           Ini = Dt;
           Ini.setSig(Ini);
        }else{
            LS_Circular posi = Buscar(-1);
            Dt.setSig(Ini);
            Ini=Dt;
            posi.setSig(Ini);
        }
        
    }

    public void InsertarFin(LS_Circular Dt){
        if(Ini==null){
            Ini=Dt;
            Ini.setSig(Ini);
        }else{
            LS_Circular posi = Buscar(-1);
            posi.setSig(Dt);
            posi.getSig().setSig(Ini);
        }
    }

    public void Eliminar(int De){
        
        if(ListaVacia()){
            return ;
        }

        LS_Circular Ne = BuscarE(De);
        if(Ne == Ini && De != Ini.getInfo()){
            System.out.println("NO se encuentra");
            return ;
        }
        
            if(Ne==Ini){
                if(Ini.getSig()==Ini){
                    Ini=null;
                }else{
                    LS_Circular aux = Buscar(-1);
                    Ini=Ini.getSig();
                    aux.setSig(Ini);
                }
            }else{
                LS_Circular posi = Buscar(De);
                posi.setSig(posi.getSig().getSig());
            }
        }


    public void Mostrar(){

    if(ListaVacia()){    
        System.out.println("Lista Vacia");
    }else{
        LS_Circular posi = Ini;
        do{
            System.out.println(posi.getInfo());
            posi=posi.getSig();
        }while (posi!=Ini);
    }

    }


    public boolean ListaVacia(){
        return Ini == null;
    }

    
    public LS_Circular Buscar(int DtB){
        LS_Circular posi = Ini;
        LS_Circular ant = posi;

        do {
            if(DtB != -1){
            if(posi.getInfo()==DtB){
                return ant;
            }
           }

            ant=posi;
            posi=posi.getSig();

        }while (posi!=Ini);
        return ant;
    }

    public LS_Circular BuscarE(int DtB){

        LS_Circular posi = Ini;

        do {
            if(posi.getInfo()==DtB){
                return posi;
            }

            posi=posi.getSig();

    
        }while (posi!=Ini);
        return posi;
    }

    public void RecorrerDer(int er){
        LS_Circular posi = Buscar(er);
        posi = posi.getSig();
        posi.setInfo(er);

        do {            
            System.out.println(posi.getSig().getInfo());
            posi=posi.getSig();

        }while (posi!=Ini);
    }

    public void RecorrerIzq(int er){
        if(ListaVacia()){
            System.out.println("Lista Vacia");
            return;
        }

        LS_Circular ref = BuscarE(er);
        if(ref.getInfo() != er){
            System.out.println("NO se encuentra");
            return;
        }

        LS_Circular posi = ref;
        do {
            System.out.println(posi.getInfo());

            if(posi == Ini){
                posi = Buscar(-1);
            }else{
                posi = Buscar(posi.getInfo());
            }
        } while (posi != ref);
    }
}
