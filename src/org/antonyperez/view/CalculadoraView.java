package org.antonyperez.view;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class CalculadoraView {
 
    private VBox view;
    private Label pantalla;
    private GridPane cuadroBotones;
 
    // Más adelante aquí se conectará el controller
 
    public CalculadoraView() {
        view = new VBox(15);
 
        view.setPadding(new Insets(15));
        view.setAlignment(Pos.CENTER);
        view.setStyle("-fx-background-color: #53C0DB;");
 
        pantalla = new Label("0");
        pantalla.setAlignment(Pos.CENTER_RIGHT);
        pantalla.setPrefSize(235, 50);
        pantalla.setFont(
            Font.font("Consolas", FontWeight.BOLD, 40)
        );
 
        cuadroBotones = new GridPane();
        cuadroBotones.setHgap(12); //interlineado entre elementos de la cuadricula
        cuadroBotones.setVgap(12);
        cuadroBotones.setAlignment(Pos.CENTER);//alineado al centro
        //crear el primer boton -- instanciar new
        Button btnUno = new Button("1");
        //tamaño(ancho y alto)
        btnUno.setPrefSize(50, 50);
        //Agregamos un estilo
        btnUno.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");
        //alpresionarse
        btnUno.setOnMousePressed(e -> {
            //cambiando el fondo
            btnUno.setStyle("-fx-background-color: #EBE4E4;");
            btnUno.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            //moviendolo en el eje Y 2px
            btnUno.setTranslateY(2);
        });
        //al soltar el click
        btnUno.setOnMouseReleased(e -> {
            //retornar el color de fondo al original
            btnUno.setStyle("-fx-background-color: #E8C3B7;");
            //mover el botton en el eje Y a la poscion original
            btnUno.setTranslateY(0);
        });

        Button btnDos = new Button("2");
        btnDos.setPrefSize(50, 50);
        btnDos.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnDos.setOnMousePressed(e -> {
            btnDos.setStyle("-fx-background-color: #EBE4E4;");
            btnDos.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnDos.setTranslateY(2);
        });
        btnDos.setOnMouseReleased(e -> {
            btnDos.setStyle("-fx-background-color: #E8C3B7;");
            btnDos.setTranslateY(0);
        });

        Button btnTres = new Button("3");
        btnTres.setPrefSize(50, 50);
        btnTres.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnTres.setOnMousePressed(e -> {
            btnTres.setStyle("-fx-background-color: #EBE4E4;");
            btnTres.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnTres.setTranslateY(2);
        });
        btnTres.setOnMouseReleased(e -> {
            btnTres.setStyle("-fx-background-color: #E8C3B7;");
            btnTres.setTranslateY(0);

                 });
        Button btnMas = new Button("+");
        btnMas.setPrefSize(50, 50);
        btnMas.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnMas.setOnMousePressed(e -> {
            btnMas.setStyle("-fx-background-color: #EBE4E4;");
            btnMas.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnMas.setTranslateY(2);
        });
        btnMas.setOnMouseReleased(e -> {
            btnMas.setStyle("-fx-background-color: #E8C3B7;");
            btnMas.setTranslateY(0);
                 });
            
        //BTN cuatro
        Button btnCuatro = new Button("4");
         btnCuatro.setPrefSize(50, 50);
        btnCuatro.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnCuatro.setOnMousePressed(e -> {
            btnCuatro.setStyle("-fx-background-color: #EBE4E4;");
            btnCuatro.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnCuatro.setTranslateY(2);
        });
        btnCuatro.setOnMouseReleased(e -> {
            btnCuatro.setStyle("-fx-background-color: #E8C3B7;");
            btnCuatro.setTranslateY(0);
                 });
        
            //Btn cinco
        Button btnCinco = new Button("5");
         btnCinco.setPrefSize(50, 50);
        btnCinco.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnCinco.setOnMousePressed(e -> {
            btnCinco.setStyle("-fx-background-color: #EBE4E4;");
            btnCinco.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnCinco.setTranslateY(2);
        });
        btnCinco.setOnMouseReleased(e -> {
            btnCinco.setStyle("-fx-background-color: #E8C3B7;");
            btnCinco.setTranslateY(0);
                 });
        
        // Btn seis
        Button btnSeis = new Button("6");
         btnSeis.setPrefSize(50, 50);
        btnSeis.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnSeis.setOnMousePressed(e -> {
            btnSeis.setStyle("-fx-background-color: #EBE4E4;");
            btnSeis.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnSeis.setTranslateY(2);
        });
        btnSeis.setOnMouseReleased(e -> {
            btnSeis.setStyle("-fx-background-color: #E8C3B7;");
            btnSeis.setTranslateY(0);
                 });
        
        
        
        //btn menos
        Button btnMenos = new Button("-");
         btnMenos.setPrefSize(50, 50);
        btnMenos.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnMenos.setOnMousePressed(e -> {
            btnMenos.setStyle("-fx-background-color: #EBE4E4;");
            btnMenos.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnMenos.setTranslateY(2);
        });
        btnMenos.setOnMouseReleased(e -> {
            btnMenos.setStyle("-fx-background-color: #E8C3B7;");
            btnMenos.setTranslateY(0);
                 });
        
        // btn siete
        Button btnSiete = new Button ("7");
         btnSiete.setPrefSize(50, 50);
        btnSiete.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnSiete.setOnMousePressed(e -> {
            btnSiete.setStyle("-fx-background-color: #EBE4E4;");
            btnSiete.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnSiete.setTranslateY(2);
        });
        btnSiete.setOnMouseReleased(e -> {
            btnSiete.setStyle("-fx-background-color: #E8C3B7;");
            btnSiete.setTranslateY(0);
                 });
        
        //btn ocho
        Button btnOcho = new Button ("8");
         btnOcho.setPrefSize(50, 50);
        btnOcho.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnOcho.setOnMousePressed(e -> {
            btnOcho.setStyle("-fx-background-color: #EBE4E4;");
            btnOcho.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnOcho.setTranslateY(2);
        });
        btnOcho.setOnMouseReleased(e -> {
            btnOcho.setStyle("-fx-background-color: #E8C3B7;");
            btnOcho.setTranslateY(0);
                 });
        
        //btn NUEVE
        Button btnNueve = new Button ("9");
         btnNueve.setPrefSize(50, 50);
        btnNueve.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnNueve.setOnMousePressed(e -> {
            btnNueve.setStyle("-fx-background-color: #EBE4E4;");
            btnNueve.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnNueve.setTranslateY(2);
        });
        btnNueve.setOnMouseReleased(e -> {
            btnNueve.setStyle("-fx-background-color: #E8C3B7;");
            btnNueve.setTranslateY(0);
                 });
        
        // btn POR
        Button btnPor = new Button ("x");
         btnPor.setPrefSize(50, 50);
        btnPor.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btnPor.setOnMousePressed(e -> {
            btnPor.setStyle("-fx-background-color: #EBE4E4;");
            btnPor.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btnPor.setTranslateY(2);
        });
        btnPor.setOnMouseReleased(e -> {
            btnPor.setStyle("-fx-background-color: #E8C3B7;");
            btnPor.setTranslateY(0);
                 });
        //agregarlo al cuadroBotones(nod, columna,fila)
        cuadroBotones.add(btnUno, 0, 3);
        cuadroBotones.add(btnDos, 1, 3);
        cuadroBotones.add(btnTres, 2, 3);
        cuadroBotones.add(btnMas, 3, 3);
        cuadroBotones.add(btnCuatro, 0, 2);
        cuadroBotones.add(btnCinco, 1, 2);
        cuadroBotones.add(btnSeis, 2, 2);
        cuadroBotones.add(btnMenos, 3, 2);
        cuadroBotones.add(btnSiete, 0, 1);
        cuadroBotones.add(btnOcho, 1, 1);
        cuadroBotones.add(btnNueve, 2, 1);
        cuadroBotones.add(btnPor, 3, 1);

 
        view.getChildren().addAll(pantalla,cuadroBotones);
    }
 
    public VBox getView() {
        return view;
    }
    
    private Button nuevoBoton (String texto) {
        Button btn = new Button(texto);
        btn.setPrefSize(50, 50);
                btn.setStyle("-fx-background-color: #8DB3AC; -fx-text-fill:white; -ft-background-radius");

        btn.setOnMousePressed(e -> {
            btn.setStyle("-fx-background-color: #EBE4E4;");
            btn.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
            btn.setTranslateY(2);
        });
        btn.setOnMouseReleased(e -> {
            btn.setStyle("-fx-background-color: #E8C3B7;");
            btn.setTranslateY(0);
                 });
        //agregarlo al 
        return btn;
    }
}