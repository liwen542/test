module cl.duoc.prueba {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens cl.duoc.prueba to javafx.fxml;
    exports cl.duoc.prueba;
    exports cl.duoc.prueba.controller;
    opens cl.duoc.prueba.controller to javafx.fxml;
}