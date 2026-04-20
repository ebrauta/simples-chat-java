package github.ebrauta.chat.controller;

import github.ebrauta.chat.ChatClient;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML
    private TextField nameField;
    @FXML
    private Button enterButton;
    @FXML
    private void initialize() {
        enterButton.setOnAction(event -> {
            String name = nameField.getText();
            if (name.isEmpty()) return;
            try {
                ChatClient client = new ChatClient();
                client.connect("localhost", 12345, name);
                openChatScreen(client, name);
            } catch (IOException e){
                System.err.println(e.getMessage());
            }
        });
    }

    private void openChatScreen(ChatClient client, String name) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/github/ebrauta/chat/chat_view.fxml"));
            Parent root = loader.load();

            ChatController controller = loader.getController();
            controller.init(client, name);

            Stage stage = (Stage) enterButton.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e){
            System.err.println(e.getMessage());
        }
    }
}
