//La clase está en el paquete views.modules.users.users
package views.modules.users.users;

//Se importa la clase Scanner para leer datos desde teclado
import java.util.Scanner;

//Se declara la clase pública
public class UsersMainView {
    
    //almacena la opción seleccionada
    private int menu;
    //es un lector de consola
    private Scanner sc = new Scanner(System.in);
    
    //Cada vez que se crea un objeto UsersMainView, se muestra el menú principal
    public UsersMainView() {
        
        do {
            
            System.out.println("\n|-------------------------------------------------------------------|");
            System.out.println("|---------------------- GESTIÓN DE USUARIOS ------------------------|");
            System.out.println("|-------------------------------------------------------------------|");
            System.out.println("    1. Usuarios");
            System.out.println("    2. Clientes");
            System.out.println("    0. Cerrar Sesión");
            System.out.println("|-------------------------------------------------------------------|");
            System.out.print("|----- Seleccione una opción : ");
            menu = sc.nextInt();
            System.out.println("|-------------------------------------------------------------------|");
            
            //Dependiendo la opción que escojan se ejecuta
            switch (menu) {
                
                case 1:
                    System.out.println("\n|-------------------------------------------------------------------|");
                    System.out.println("|---------------------------- USUARIOS -----------------------------|");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                    
                case 2:
                    System.out.println("\n|-------------------------------------------------------------------|");
                    System.out.println("|---------------------------- CLIENTES -----------------------------|");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                    
                case 0:
                    System.out.println("|----- ¡Sesión Cerrada! ...");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                    
                default:
                    System.out.println("|----- ¡Opción No Válida!");
                    System.out.println("|-------------------------------------------------------------------|");
                }
           
            } while (menu != 0);
        }
    }
    

