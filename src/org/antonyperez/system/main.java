package org.antonyperez.system;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class main extends Application { 
    @Override
    public void start(Stage escenarioPrincipal) throws Exception {
        //nodos
        VBox raiz = new VBox();
        
        //escena
        Scene escena = new Scene(raiz);
        
        //Cargar escena y mostrar escenarios principal
        escenarioPrincipal.setTitle("Calculadora de Antony");
        escenarioPrincipal.setScene(escena);
        escenarioPrincipal.show();
    }
         public static void main (String[] args) {
    launch(args);
     }
}
