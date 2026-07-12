module com.example.dailysystem {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.dailysystem to javafx.fxml;
    exports com.example.dailysystem;
}