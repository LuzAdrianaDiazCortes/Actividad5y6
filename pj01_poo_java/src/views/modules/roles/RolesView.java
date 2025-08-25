//La clase pertenece al paquete views.modules.roles
package views.modules.roles;

//Importa la clase Scanner, que permite leer datos ingresados por el usuario desde la consola
import java.util.Scanner;

//Se declara la clase pública
public class RolesView {
    
    //variable entera privada para almacenar la opción seleccionada por el usuario
    private int menu;
    //objeto Scanner que sirve para leer la opción desde la consola
    private Scanner sc = new Scanner(System.in);
    
    //Constructor de la clase
    public RolesView() {
        
        //Se imprime en consola el menú de gestión de roles con varias opciones
        do {
            
            System.out.println("\n|-------------------------------------------------------------------|");
            System.out.println("|------------------------ GESTIÓN DE ROLES -------------------------|");
            System.out.println("|-------------------------------------------------------------------|");
            System.out.println("    1. Registrar Rol");
            System.out.println("    2. Listar Roles");
            System.out.println("    3. Actualizar Rol");
            System.out.println("    4. Eliminar Rol");
            System.out.println("    0. Cerrar Sesión");
            System.out.println("|-------------------------------------------------------------------|");
            System.out.print("|----- Seleccione una opción : ");
            menu = sc.nextInt();
            System.out.println("|-------------------------------------------------------------------|");
            
            //Dependiendo de lo que el usuario elija se ejecuta
            switch (menu) {
                
                case 1:
                    System.out.println("\n|-------------------------------------------------------------------|");
                    System.out.println("|------------------------- REGISTRAR ROL ---------------------------|");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                    
                case 2:
                    System.out.println("\n|-------------------------------------------------------------------|");
                    System.out.println("|------------------------- LISTAR ROLES ----------------------------|");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                    
                case 3:
                    System.out.println("\n|-------------------------------------------------------------------|");
                    System.out.println("|------------------------- ACTUALIZAR ROL --------------------------|");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                    
                case 4:
                    System.out.println("\n|-------------------------------------------------------------------|");
                    System.out.println("|-------------------------- ELIMINAR ROL ---------------------------|");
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
