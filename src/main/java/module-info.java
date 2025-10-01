module com.example.battleship {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens battleship.ui to javafx.fxml;
    exports battleship.ui;
}