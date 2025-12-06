module com.isaiassystems.secuencial2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.secuencial2 to javafx.fxml;
    exports com.isaiassystems.secuencial2;
    exports com.isaiassystems.secuencial2.controller;
    opens com.isaiassystems.secuencial2.controller to javafx.fxml;
}