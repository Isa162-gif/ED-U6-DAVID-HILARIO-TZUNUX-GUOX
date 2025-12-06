module com.isaiassystems.secuencial1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.secuencial1 to javafx.fxml;
    exports com.isaiassystems.secuencial1;
    exports com.isaiassystems.secuencial1.controller;
    opens com.isaiassystems.secuencial1.controller to javafx.fxml;
}