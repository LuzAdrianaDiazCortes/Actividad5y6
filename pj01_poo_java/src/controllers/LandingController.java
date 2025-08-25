//La clase está dentro del paquete controllers
package controllers;

//Esta es la Vista, Se importa la clase LandingView, que está en el paquete views.landing.
 import views.landing.LandingView;

//controlador que manejará la lógica de la pantalla de inicio
public class LandingController {
    
    //Se declara un atributo privado
    private LandingView landingView;
    
    //Se define el constructor de la clase
    public LandingController() {
        
        //Dentro del constructor, se inicializa la vista creando un objeto de tipo LandingView.
        landingView = new LandingView();
    }
    
}
