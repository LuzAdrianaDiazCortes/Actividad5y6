//paquete que maneja el enrutamiento entre los controladores de la aplicación
package routes;

//Se importa la clase UsersController, que está dentro del paquete controllers
import controllers.UsersController;

//Se declara la clase pública
public class RouterControllers {
    
    //Se define un atributo privado
    private UsersController usersController;
    
    //Se define el constructor de la clase RouterControllers
    public RouterControllers() {
        
        //Dentro del constructor, se crea un nuevo objeto de tipo UsersController
        usersController = new UsersController();
    
}
    
}