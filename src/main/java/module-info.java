module cl.duoc.sonidosur.sonidosureventos {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.sonidosur.sonidosureventos to javafx.fxml;
    exports cl.duoc.sonidosur.sonidosureventos;
}