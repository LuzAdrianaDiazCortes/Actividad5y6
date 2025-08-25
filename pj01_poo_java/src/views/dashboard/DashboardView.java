//Esta clase está dentro del paquete views.dashboard
package views.dashboard;

//Importa la clase Scanner, que se usa para leer datos ingresados por el usuario desde la consola
import java.util.Scanner;

//Se define la clase pública
public class DashboardView {
    
    //una variable privada entera que guarda la opción que el usuario selecciona
    private int menu;
    //es un objeto Scanner que permite leer entradas desde la consola (System.in)
    private Scanner sc = new Scanner(System.in);
    
    //Constructor de la clase
    public DashboardView() {
        
        // como se vera el menú
        do {
            
            System.out.println("\n|-------------------------------------------------------------------|");
            System.out.println("|---------------------------- DASHBOARD ----------------------------|");
            System.out.println("|-------------------------------------------------------------------|");
            System.out.println("    1. Gesti?n de Roles");
            System.out.println("    2. Gesti?n de Usuarios");
            System.out.println("    0. Cerrar Sesi?n");
            System.out.println("|-------------------------------------------------------------------|");
            System.out.print("|----- Seleccione una opci?n : ");
            menu = sc.nextInt();
            System.out.println("|-------------------------------------------------------------------|");
            
            //Dependiendo de la opción que ingrese el usuario se reflejaran las opciones
            switch (menu) {
                
                case 1:
                    System.out.println("\n|-------------------------------------------------------------------|");
                    System.out.println("|------------------------ GESTI?N DE ROLES -------------------------|");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                    
                case 2:
                    System.out.println("\n|-------------------------------------------------------------------|");
                    System.out.println("|---------------------- GESTI?N DE USUARIOS ------------------------|");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                    
                case 0:
                    System.out.println("|----- ?Sesi?n Cerrada! ...");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                    
                default:
                    System.out.println("|----- ?Opci?n No V?lida!");
                    System.out.println("|-------------------------------------------------------------------|");
                    }
            
                  //Si selecciona 0, el bucle termina y el programa vuelve al flujo principal
                } while (menu != 0);
            }
           
        }
    
    

