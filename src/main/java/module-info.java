module vallegrande.sistemastareas {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires java.desktop; // 👈 AGREGA ESTO

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires com.almasb.fxgl.all;

    opens vallegrande.sistemastareas to javafx.fxml;
    exports vallegrande.sistemastareas;
}