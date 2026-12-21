package Unidad1_listas_enlazadas.A25630177_01;
import java.util.*;

//Emiliano Gael Alvarado Iniguez
// Manejo de tipos de datos abstractos o definidos por el usuario
// Implementacion de una agenda

public class A25630177_01 {

    static int Tmax=10;
    static Contacto[] agenda = new Contacto[Tmax];
    static Scanner sc = new Scanner(System.in); 

    public static void Inicializar(){
        System.out.println("Inicializar");
        for(int j=0; j<Tmax; j++){
            agenda[j]=new Contacto(-1,"*","*","*","*");
            System.out.println(agenda[j]);
        }
    }

    public static void Agregar(){
        System.out.println("Agregar");
        int posi = Buscar();

        if(posi==-1){
            System.out.println("Agenda Llena");
        }else{
        agenda[posi].SetID(posi);
        System.out.println("Nombre:");
        agenda[posi].SetNOM(sc.next());
        System.out.println("Telefono: ");
        agenda[posi].SetTEL(sc.next());
        System.out.println("Email: ");
        agenda[posi].SetEMAIL(sc.next());
        System.out.println("Direccion: ");
        agenda[posi].SetDIRECCION(sc.next());
     }
    }

    public static void Eliminar(){
        String TelELim;
        String sn;
        System.out.println("Eliminar");
        System.out.println("Ingrese el Telefono del Contacto a eliminar");
        TelELim=sc.next();
        int posi = Buscar(TelELim);

        if(posi==-1){
            System.out.println("No se encuentra el contacto");
        }else{
            if(agenda[posi].GetTEL().equals(TelELim)){
                System.out.println("Confirmar la Eliminacion de: "+agenda[posi].GetTEL()+"?"+"(Si/No)");
                sn=sc.next();
                if(sn.equalsIgnoreCase("si")){
                    agenda[posi]=new Contacto(-1,"*","*","*","*");
                    Consultar();
                }else{
                    System.out.println("Cancelado");
                }
            }
        }
    }

    public static void Modificar(){
        String Telmdf;
        System.out.println("Modificar");
        System.out.println("Ingrese el Telefono del Contacto a modificar");
        Telmdf=sc.next();
        int posi = Buscar(Telmdf);

        if(posi==-1){
            System.out.println("No existe");
        }else{

            int op=0;
            do{
                System.out.println("Nom \tTel \tEmail \tDir");
                System.out.print("\t"+agenda[posi].GetNOM());
                System.out.print("\t"+agenda[posi].GetTEL());
                System.out.print("\t"+agenda[posi].GetEMAIL());
                System.out.println("\t"+agenda[posi].GetDIRECCION());


                System.out.println("1.Nombre");
                System.out.println("2.Telefono");
                System.out.println("3.Email");
                System.out.println("4.Direccion");
                System.out.println("5.Salir");
                op=sc.nextInt();

                switch(op){

                    case 1:
                        System.out.println("Nuevo nombre:");
                        agenda[posi].SetNOM(sc.next());
                    break;

                    case 2:
                        System.out.println("Nuevo Telefono");
                        agenda[posi].SetTEL(sc.next());
                    break;

                    case 3:
                        System.out.println("Nuevo Email");
                        agenda[posi].SetEMAIL(sc.next());
                    break;

                    case 4:
                        System.out.println("Nueva Direccion");
                        agenda[posi].SetDIRECCION(sc.next());
                    break;
                }
            }while(op!=5);
        
        }
    }

    public static int Buscar(){
       // System.out.println("Buscar");
        for(int j=0; j<Tmax; j++){
            if(agenda[j].GetID()==-1){
                return j;
            }
        }
        return -1;
    }


    public static int Buscar(String n){
        System.out.println("Buscar");
        for(int j=0; j<Tmax; j++){
            if(agenda[j].GetTEL().equals(n)){
                return j;
            }
        }
        return -1;
    }

    public static void Consultar(){
        System.out.println("Consultar");
        System.out.println("Num \tID \tNombre \tTel \tEmail \tDir");
        for(int j=0; j<Tmax; j++){
            System.out.print(j+1);
            System.out.print("\t"+agenda[j].GetID());
            System.out.print("\t"+agenda[j].GetNOM());
            System.out.print("\t"+agenda[j].GetTEL());
            System.out.print("\t"+agenda[j].GetEMAIL());
            System.out.println("\t"+agenda[j].GetDIRECCION());
        }
    }

    public static void main(String[] args) {
        Inicializar();
        int op=0;
        while (op != 7) {
            System.out.println("1.Inicializar");
            System.out.println("2.Agregar");
            System.out.println("3.Eliminar");
            System.out.println("4.Modificar");
            System.out.println("5.Buscar");
            System.out.println("6.Consultar");
            System.out.println("7.Fin");
            op=sc.nextInt();

            switch(op){

                case 1:
                    Inicializar();
                break;

                case 2: 
                    Agregar();
                break;

                case 3:
                    Eliminar();
                break;

                case 4:
                    Modificar();
                break;

                case 5:
                    Buscar();
                    System.out.println("Numero de telefono a buscar:");
                    int posi = Buscar(sc.next());
                    if(posi==-1){
                        System.out.println("No se encuentra");
                    }else{
                        System.out.println("Nom \tTel \tEmail \tDir");
                        System.out.print("\t"+agenda[posi].GetNOM());
                        System.out.print("\t"+agenda[posi].GetTEL());
                        System.out.print("\t"+agenda[posi].GetEMAIL());
                        System.out.println("\t"+agenda[posi].GetDIRECCION());

                    }
                break;

                case 6:
                    Consultar();
                break;
            }
        }
        
    }
    
}