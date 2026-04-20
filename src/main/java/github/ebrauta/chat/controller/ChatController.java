package github.ebrauta.chat.controller;

import github.ebrauta.chat.ChatClient;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.IOException;

public class ChatController {
    @FXML
    private TextArea chatArea;
    @FXML
    private TextField inputField;
    @FXML
    private Button sendButton;

    private ChatClient client;
    private String username;

    public void init(ChatClient client, String username) {
        this.client = client;
        this.username = username;
        listenServer();
    }

    private void listenServer() {
        new Thread(() -> {
            try {
                String msg;
                while ((msg = client.getIn().readLine()) != null) {
                    String finaMsg = msg;
                    Platform.runLater(() -> {
                        chatArea.appendText(finaMsg + "\n");
                        chatArea.setScrollTop(Double.MAX_VALUE);
                    });
                }
            } catch (IOException e) {
                Platform.runLater(() -> chatArea.appendText("Conexão encerrada. \n"));
            }
        }).start();
    }

    @FXML
    private void initialize() {
        sendButton.setOnAction(event -> sendMessage());
        inputField.setOnAction(event -> sendMessage());
    }

    private void sendMessage() {
        String text = inputField.getText();
        if (text.isEmpty()) return;
        client.send(text);
        inputField.clear();
    }
}
