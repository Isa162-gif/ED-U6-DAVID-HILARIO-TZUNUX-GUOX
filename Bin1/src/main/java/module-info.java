module com.isaiassystems.bin1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.bin1 to javafx.fxml;
    exports com.isaiassystems.bin1;
    exports com.isaiassystems.bin1.controller;
    opens com.isaiassystems.bin1.controller to javafx.fxml;
}