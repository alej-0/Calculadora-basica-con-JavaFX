module ec.edu.esfot.holamundo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens ec.edu.esfot.holamundo to javafx.fxml;
    exports ec.edu.esfot.holamundo;
}