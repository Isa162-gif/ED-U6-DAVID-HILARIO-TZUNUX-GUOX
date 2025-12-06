module com.isaiassystems.secuencial3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.secuencial3 to javafx.fxml;
    exports com.isaiassystems.secuencial3;
    exports com.isaiassystems.secuencial3.controller;
    opens com.isaiassystems.secuencial3.controller to javafx.fxml;
}