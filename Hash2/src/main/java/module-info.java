module com.isaiassystems.hash2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.hash2 to javafx.fxml;
    exports com.isaiassystems.hash2;
    exports com.isaiassystems.hash2.controller;
    opens com.isaiassystems.hash2.controller to javafx.fxml;
}