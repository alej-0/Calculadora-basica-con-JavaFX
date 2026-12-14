package ec.edu.esfot.holamundo;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;


public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        Label etiqueta = new Label("¡Hola Mundo ESFOT!");
        Label nombre=new Label("Daniel Bravo");
        Label resultado = new Label("");
        Label saltodelinea1 =new Label("");
        Label saltodelinea2 =new Label("");
        Label saltodelinea3 =new Label("");
        Label saltodelinea4 =new Label("");
        Label saltodelinea5 =new Label("");
        Label saltodelinea6 =new Label("");
        Label saltodelinea7 =new Label("");
        Label saltodelinea8 =new Label("");
        Button btnSaludar = new Button("Saludar");
        Button btnCaMbiarNombre = new Button("Cambiar Nombre");
        Button btnLimpiar = new Button("Limpiar");
        Button btnSumar = new Button("Sumar");
        Button btnRestar = new Button("Restar");
        Button btnMultiplicar = new Button("Multiplicar");
        Button btnDividir = new Button("Dividir");
        TextField campo1=new TextField();
        TextField campo2=new TextField();


        btnSaludar.setOnAction(evento->{
            etiqueta.setText("Hola a todos!!!!!!!");
        });

        btnLimpiar.setOnAction(evento->{
            etiqueta.setText("");
            nombre.setText("");
        });

        btnSumar.setOnAction(evento->{
            int a, b;
            a = Integer.parseInt(campo1.getText());
            b = Integer.parseInt(campo2.getText());
            int c=a+b;
            resultado.setText(String.valueOf(c));
        });

        btnRestar.setOnAction(evento->{
            int a, b;
            a = Integer.parseInt(campo1.getText());
            b = Integer.parseInt(campo2.getText());
            int c=a-b;
            resultado.setText(String.valueOf(c));
        });

        btnMultiplicar.setOnAction(evento->{
            float a, b;
            a = Float.parseFloat(campo1.getText());
            b = Float.parseFloat(campo2.getText());
            float c=a*b;
            resultado.setText(String.valueOf(c));
        });

        btnDividir.setOnAction(evento->{
            float a, b;
            a = Float.parseFloat(campo1.getText());
            b = Float.parseFloat(campo2.getText());
            if (b>0){float c=a/b;resultado.setText(String.valueOf(c));}
            else{resultado.setText("No se puede dividir para 0");}
        });

        btnCaMbiarNombre.setOnAction(evento->{
            nombre.setText("Alejandro Jauregui");});

        VBox contenedor = new VBox();

        contenedor.setAlignment(Pos.CENTER);
        contenedor.getChildren().add(etiqueta);
        contenedor.getChildren().add(saltodelinea1);
        contenedor.getChildren().add(btnSaludar);
        contenedor.getChildren().add(saltodelinea2);
        contenedor.getChildren().add(btnLimpiar);
        contenedor.getChildren().add(saltodelinea3);
        contenedor.getChildren().add(nombre);
        contenedor.getChildren().add(saltodelinea4);
        contenedor.getChildren().add(btnCaMbiarNombre);
        contenedor.getChildren().add(saltodelinea5);
        contenedor.getChildren().add(btnSumar);
        contenedor.getChildren().add(saltodelinea6);
        contenedor.getChildren().add(btnRestar);
        contenedor.getChildren().add(saltodelinea7);
        contenedor.getChildren().add(btnMultiplicar);
        contenedor.getChildren().add(saltodelinea8);
        contenedor.getChildren().add(btnDividir);
        contenedor.getChildren().add(resultado);
        contenedor.getChildren().add(campo1);
        contenedor.getChildren().add(campo2);




        Scene escena = new Scene(contenedor, 600, 600);

        stage.setTitle("Mi primera aplicación");
        stage.setScene(escena);
        stage.show();
    }
}