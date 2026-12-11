module gerenciadorCinema {
    requires javafx.controls;
    requires javafx.fxml;
    opens org.openjfx.ui to javafx.fxml;
    opens org.openjfx.ui.controller to javafx.fxml;
    opens org.openjfx.model to javafx.base;
    exports org.openjfx.ui;




}
