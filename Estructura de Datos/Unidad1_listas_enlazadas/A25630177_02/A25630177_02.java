package Unidad1_listas_enlazadas.A25630177_02;
import java.util.*;

//Emiliano Gael Alvarado Iniguez
// Manejo de tipos de datos abstractos o definidos por el usuario
// Implementacion de una agenda

public class A25630177_02 {

    static Scanner sc = new Scanner(System.in); 
    static Contacto Inicio;

    public static void Inicializar(){
        System.out.println("Inicializar");
        Inicio=null;
    }

    public static void Agregar(){
        System.out.println("Agregar");
        Contacto posi = Buscar();
        Contacto nuevo=new Contacto(-1,"*","*","*","*",null);

        if(posi==null){
            Inicio=nuevo;
        }else{
            posi.SetSIGUIENTE(nuevo);
        }
        if(posi==null){
            nuevo.SetID(1);
        }else{
            nuevo.SetID(posi.GetID()+1);
        }
            System.out.println("Nombre");
            nuevo.SetNOM(sc.next());
            System.out.println("Telefono");
            nuevo.SetTEL(sc.next());
            System.out.println("Email");
            nuevo.SetEMAIL(sc.next());
            System.out.println("Domicilio");
            nuevo.SetDIRECCION(sc.next());
    }

    public static void Eliminar(){
        
        System.out.println("Eliminar.");
        System.out.println("Número de teléfono a eliminar");
        String eb = sc.next();
        Contacto posi = Buscar(eb);
        if (posi == null) {
            System.out.println("El numero de telefono no se encuentra");
        } else {
            Contacto EE;
            if (Inicio.GetTEL().equals(eb)) {
                EE = Inicio;
            }else {
                EE = posi.GetSIGUIENTE();
            }
            System.out.println("NOM\tTEL\tEMAIL\tDIRECCION");
            System.out.print(posi.GetSIGUIENTE().GetNOM());
            System.out.print("\t" + posi.GetSIGUIENTE().GetTEL());
            System.out.print("\t" + posi.GetSIGUIENTE().GetEMAIL());
            System.out.println("\t" + posi.GetSIGUIENTE().GetDIRECCION());
            System.out.println("¿Estas seguro de eliminarlo S/N?");
            String resp = sc.next().toUpperCase();
            if (resp.equals("S")) {
                if (Inicio.GetTEL().equals(eb)) {
                    Inicio = Inicio.GetSIGUIENTE();
                } else {
                   posi.SetSIGUIENTE(posi.GetSIGUIENTE().GetSIGUIENTE());
                }
            }else{
                System.out.println("Operación cancelada");
            }

        }
    }

    public static void Modificar(){
        System.out.println("Modificar");
        System.out.println("Número de telefono a modificar: ");
        String EM = sc.next();
        Contacto posi = Buscar(EM);

        //int posi = Buscar(sc.next());
        if (posi == null) {
            System.out.println("El numero de telefono no se encuentra");
        } else {
            Contacto EE;
            if (Inicio.GetTEL().equals(EM)) {
                EE = Inicio;
            } else {
                EE = posi.GetSIGUIENTE();
            }
            int op = 0;
            while (op != 5) {
                System.out.println("NOM \nTEL \tEMAIL \tDIRECCION");
                System.out.print("\t" + EE.GetNOM());
                System.out.print("\t" + EE.GetTEL());
                System.out.print("\t" + EE.GetEMAIL());
                System.out.println("\t" + EE.GetDIRECCION());
                System.out.println("1) Nombre\n2) Telefono\n3) Email\n4) Dirección\n5) Salir");
                System.out.println("Seleccione campo a modificar:");
                op = sc.nextInt();
                switch (op) {
                    case 1:
                        System.out.println("Nuevo nombre");
                        EE.SetNOM(sc.next());
                        break;
                    case 2:
                        System.out.println("Nuevo telefono");
                        EE.SetTEL(sc.next());
                        break;
                    case 3:
                        System.out.println("Nuevo email");
                        EE.SetEMAIL(sc.next());
                        break;
                    case 4:
                        System.out.println("Nuevo Direccion");
                        EE.SetDIRECCION(sc.next());
                        break;
                }
            }
        }
    }

    public static Contacto Buscar(){
       // System.out.println("Buscar");
        Contacto posi, anterior;
        anterior=posi=Inicio;
        while(posi!=null){
            posi=posi.GetSIGUIENTE();
        }
        return anterior;
    }


    public static Contacto Buscar(String EB){
       // System.out.println("Buscar");
        Contacto posi, anterior;
        anterior=posi=Inicio;
        while(posi!=null){
            if(posi.GetTEL().equals(EB)){
                return anterior;
            }else{
                anterior=posi;
                posi=posi.GetSIGUIENTE();
            }
        }
        return null;
    }

    public static void Consultar(){
        System.out.println("Consultar");
        Contacto posi=Inicio;
        if(posi==null){
            System.out.println("Estructura vacia");
        }else{
            while(posi!=null){
                System.out.print(posi.GetID());
                System.out.print("\t"+posi.GetID());
                System.out.print("\t"+posi.GetNOM());
                System.out.print("\t"+posi.GetTEL());
                System.out.print("\t"+posi.GetEMAIL());
                System.out.println("\t"+posi.GetDIRECCION());
                posi=posi.GetSIGUIENTE();
            }   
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
                    System.out.println("Número de telefono a buscar: ");
                    String EB = sc.next();
                    Contacto posi = Buscar(EB);
                    //int posi = Buscar(sc.next());

                    if (posi == null) {
                        System.out.println("El numero de telefono no se encuentra");
                    } else {
                        Contacto EE;
                        if (Inicio.GetTEL().equals(EB)) {
                            EE = Inicio;
                        } else {
                            EE = posi.GetSIGUIENTE();
                        }
                        System.out.println("NOM \nTEL \tEMAIL \tDIRECCION");
                        System.out.print("\t" + EE.GetNOM());
                        System.out.print("\t" + EE.GetTEL());
                        System.out.print("\t" + EE.GetEMAIL());
                        System.out.println("\t" + EE.GetDIRECCION());
                    }
                    Buscar();
                break;

                case 6:
                    Consultar();
                break;
            }
        }
        
    }
    
}