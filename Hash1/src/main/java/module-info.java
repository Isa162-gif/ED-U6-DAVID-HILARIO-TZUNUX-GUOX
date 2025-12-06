module com.isaiassystems.hash1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.hash1 to javafx.fxml;
    exports com.isaiassystems.hash1;
    exports com.isaiassystems.hash1.controller;
    opens com.isaiassystems.hash1.controller to javafx.fxml;
}