//La clase está en el paquete views.modules.users.customers
package views.modules.users.customers;

//Importa la clase Scanner para poder leer entradas desde el teclado.
import java.util.Scanner;

//Se declara la clase pública
public class CustomersView {
    
    //variable entera que guarda la opción seleccionada por el usuario
    private int menu;
    //objeto Scanner que permite leer lo que el usuario escribe en consola.
    private Scanner sc = new Scanner(System.in);
    
    //Constructor de la clase
    public CustomersView(){ 
            
            //Se imprime un menú en consola
            do {
        
                System.out.println("\n|-------------------------------------------------------------------|");
                System.out.println("|---------------------------- CLIENTES -----------------------------|");
                System.out.println("|-------------------------------------------------------------------|");
                System.out.println("    1. Registrar Cliente");
                System.out.println("    2. Listar Clientes");
                System.out.println("    3. Consultar Cliente");
                System.out.println("    4. Actualizar Cliente");
                System.out.println("    5. Eliminar Cliente");
                System.out.println("    0. Cerrar Sesión");
                System.out.println("|-------------------------------------------------------------------|");
                System.out.print("|----- Seleccione una opción : ");
                menu = sc.nextInt();
                System.out.println("|-------------------------------------------------------------------|");
                
                //Según la opción que el usuario escoja se ejecuta
                switch (menu) {
                    
                    case 1:
                        System.out.println("\n|-------------------------------------------------------------------|");
                        System.out.println("|----------------------- REGISTRAR CLIENTE -------------------------|");
                        System.out.println("|-------------------------------------------------------------------|");
                        break;
                        
                    case 2:
                        System.out.println("\n|-------------------------------------------------------------------|");
                        System.out.println("|------------------------ LISTAR CLIENTES --------------------------|");
                        System.out.println("|-------------------------------------------------------------------|");
                        break;
                    
                    case 3:
                        System.out.println("\n|-------------------------------------------------------------------|");
                        System.out.println("|----------------------- CONSULTAR CLIENTE -------------------------|");
                        System.out.println("|-------------------------------------------------------------------|");
                        break;
                        
                    case 4:
                        System.out.println("\n|-------------------------------------------------------------------|");
                        System.out.println("|----------------------- ACTUALIZAR CLIENTE ------------------------|");
                        System.out.println("|-------------------------------------------------------------------|");
                        break;
                        
                    case 5:
                        System.out.println("\n|-------------------------------------------------------------------|");
                        System.out.println("|------------------------ ELIMINAR CLIENTE -------------------------|");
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
    

