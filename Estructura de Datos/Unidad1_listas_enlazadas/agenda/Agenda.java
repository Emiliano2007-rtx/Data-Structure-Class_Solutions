package Unidad1_listas_enlazadas.agenda;
import java.util.*;

public class Agenda {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        String nom;
        String Tel;
        String opc="";
        int Intopc=0;
        String Nombres [] = new String[10];
        String Tels [] = new String[10];

        do{
            System.out.println("\n");
            System.out.println("AGENDA: ");
            System.out.println("-------------");
            System.out.println("1.Agregar");
            System.out.println("2.Eliminar");
            System.out.println("3.Modificar");
            System.out.println("4.Buscar");
            System.out.println("5.Consultar");
            System.out.println("6.Salir");

        try {
             
            opc=sc.next();
            Intopc=Integer.parseInt(opc);

            switch(Intopc){

                case 1:  
                int j=0;
                String c = "";
                    do{
                    try{    
                        System.out.println("Nombre:");
                        sc.nextLine();
                        nom=sc.nextLine();
                        System.out.println("Telefono:");
                        Tel=sc.nextLine();

                        Nombres[j]=nom;
                        Tels[j]=Tel;

                        System.out.println("Agregar otro?: (s/n)");
                        c=sc.next();
                        j++;

                        System.out.println("");
                        System.out.println("Guardado");
                        System.out.println("");

                    }catch(ArrayIndexOutOfBoundsException e){
                        System.out.println("Fuera de Rango");
                    }
                    }while(c.equalsIgnoreCase("s"));
                    
                    
                break;


                case 2:
                    String tel=""; 
                    c="";                
                    System.out.println("Ingrese el Telefono de la Persona que desea eliminar:");
                    sc.nextLine();
                    tel=sc.nextLine();

                    for(int i=0; i<Tels.length; i++){
                        if(tel.equals(Tels[i])){
                           System.out.println("Confirmar eliminacion de :"+Nombres[i]+":"+Tels[i]+" (s/n)");
                           c=sc.next();
                           if(c.equalsIgnoreCase("s")){
                                Tels[i]=null;
                                System.out.println("Persona eliminada");
                           }
                        }else{
                            System.out.println("No existe");
                            break;
                        }
                    }
                break;

                case 3:
                nom="";
                tel="";
                c="";
                System.out.println("Ingrese el Telefono de la Persona que desea modificar:");
                sc.nextLine();
                tel=sc.nextLine();

                for(int i=0; i<Tels.length; i++){
                    if(tel.equals(Tels[i])){
                        System.out.println("Quieres modificar a : " + Nombres[i] + ":" + Tels[i] + "?" + "(s/n)");
                        c=sc.next();
                        if(c.equalsIgnoreCase("s")){
                            System.out.println("Agrege el nuevo nombre: ");
                            sc.nextLine();
                            nom=sc.nextLine();
                            Nombres[i]=nom;
                            System.out.println("Modificado correctamente");
                        }
                    }
                }   
                break;


                case 4:    
                tel="";
                System.out.println("Buscar por Telefono:");
                sc.nextLine();
                tel=sc.nextLine();

                int i=0;
                boolean ct = true;
                while(ct!=false && i<Tels.length){
                try{    
                    if(tel.equalsIgnoreCase(Tels[i])){
                        System.out.println(Nombres[i]+":"+Tels[i]);
                        ct=false;
                    }
                    i++;
                }catch(Exception e){
                    System.out.println("Fuera de Rango");
                }  
                } 

                break;


                case 5:

                System.out.println("Registros Totales:");

                for(int x=0; x<10; x++){
                if(Nombres[x] != null && Tels[x] != null){
                 System.out.println(Nombres[x]+":"+Tels[x]);
                }
                }

                break;
            }

            } catch (Exception e) {
                System.out.println("Solo numeros");
            }   
        }while(Intopc!=6);


    }
}