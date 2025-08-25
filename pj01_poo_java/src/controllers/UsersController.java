//La clase pertenece al paquete controllers
package controllers;

//esta vista es para gestionar clientes dentro del sistema
import views.modules.users.customers.CustomersView;

//Se declara la clase pública
public class UsersController {    
        
        //Se define un atributo privado
        private CustomersView customersView;
        
        //Se define el constructor de la clase
        public UsersController() {
            
            //Dentro del constructor, se inicializa la vista CustomersView creando un nuevo objeto
            customersView = new CustomersView();
        }
    }
    

