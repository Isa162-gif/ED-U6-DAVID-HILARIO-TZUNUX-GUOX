module com.isaiassystems.bin2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.bin2 to javafx.fxml;
    exports com.isaiassystems.bin2;
    exports com.isaiassystems.bin2.controller;
    opens com.isaiassystems.bin2.controller to javafx.fxml;
}