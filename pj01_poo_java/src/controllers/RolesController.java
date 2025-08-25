//Esta clase pertenece al paquete controllers
package controllers;

//Se importa la clase RolesView
import views.modules.roles.RolesView;

//Se declara la clase pública
public class RolesController {
    //Este atributo representa la vista que muestra la gestión de roles
    private RolesView rolesView;
    
    //Se define el constructor de la clase
    public RolesController() {
        
        //Dentro del constructor, se inicializa la vista creando un nuevo objeto RolesView
        rolesView = new RolesView();
    }
    
}
