module cl.duoc.tecnofix {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.tecnofix to javafx.fxml;
    opens cl.duoc.tecnofix.controller to javafx.fxml;
    opens cl.duoc.tecnofix.model to javafx.base;

    exports cl.duoc.tecnofix;
}