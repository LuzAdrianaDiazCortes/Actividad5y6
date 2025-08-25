//esta clase pertenece al paquete controllers
package controllers;

//Se importa la clase DashboardView, que está en el paquete views.dashboard
import views.dashboard.DashboardView;

//Se declara la clase pública
public class DashboardController {
    
    //Se declara un atributo privado
    private DashboardView dashboardView;
    
    //Se define el constructor de la clase
    public DashboardController() {
        
        //Dentro del constructor, se crea un nuevo objeto DashboardView y se asigna a la variable DashboardView
        dashboardView = new DashboardView();
    }
}
