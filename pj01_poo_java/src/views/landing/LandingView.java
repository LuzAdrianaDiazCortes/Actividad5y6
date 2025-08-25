//La clase está dentro del paquete views.landing
package views.landing;

//Importa la clase Scanner, que se usa para leer entradas de teclado desde la consola.
import java.util.Scanner; 

//Declara la clase pública
public class LandingView {
    
    //guarda la opción que el usuario selecciona.
    private int menu;
    //objeto de tipo Scanner para leer la opción desde la consola (System.in)
    private Scanner sc = new Scanner(System.in);
    
    //Constructor de la clase
    public LandingView() {
        
        //Imprime en pantalla un menú de bienvenida
        do{ 
            
            System.out.println("\n|-------------------------------------------------------------------|");
            System.out.println("|----------------------------- EMPRESA -----------------------------|");
            System.out.println("|-------------------------------------------------------------------|");
            System.out.println("    1. Iniciar SesiÃ³n");
            System.out.println("    2. Registrarse");
            System.out.println("    0. Salir");
            System.out.println("|-------------------------------------------------------------------|");
            System.out.print("|----- Seleccione una opciÃ³n: ");
            menu = sc.nextInt();
            System.out.println("|-------------------------------------------------------------------|");
            
            // Dependiendo lo que el usuario ingrese se ejecutara
            switch (menu) {
                
                case 1:
                    System.out.println("\n|-------------------------------------------------------------------|");
                    System.out.println("|------------------------- INICIAR SESIÓN --------------------------|");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                case 2: 
                    System.out.println("\n|-------------------------------------------------------------------|");
                    System.out.println("|--------------------------- REGISTRARSE ---------------------------|");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                case 0:
                    System.out.println("|----- ¡Hasta Pronto! ...");
                    System.out.println("|-------------------------------------------------------------------|");
                    break;
                default:
                    System.out.println("|----- ¡Opción No Válida!");
                    System.out.println("|-------------------------------------------------------------------|");
                }
              //Cuando selecciona 0, se muestra el mensaje ?¡Hasta pronto!? y se termina la ejecución de la vista
            } while (menu != 0);
        }
    }
    
