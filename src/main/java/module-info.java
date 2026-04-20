module github.ebrauta.chat {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens github.ebrauta.chat to javafx.fxml;
    exports github.ebrauta.chat;
    exports github.ebrauta.chat.controller;
    opens github.ebrauta.chat.controller to javafx.fxml;
}