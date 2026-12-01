module cl.duoc.sonidosur.sonidosureventos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.sonidosur.sonidosureventos to javafx.fxml;
    opens cl.duoc.sonidosur.sonidosureventos.controller to javafx.fxml;
    exports cl.duoc.sonidosur.sonidosureventos;
}