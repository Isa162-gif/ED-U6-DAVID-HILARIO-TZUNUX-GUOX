module com.isaiassystems.has3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.has3 to javafx.fxml;
    exports com.isaiassystems.has3;
}