module embotelladora.demo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens embotelladora.demo to javafx.fxml;
    exports embotelladora.demo;
}