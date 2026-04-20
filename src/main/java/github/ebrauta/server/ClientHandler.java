package github.ebrauta.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private Socket socket;
    private PrintWriter out;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        ) {
            out = new PrintWriter(socket.getOutputStream(), true);
            ChatServer.users.add(out);
            String username = in.readLine();
            String msg;
            while ((msg = in.readLine()) != null) {
                for (PrintWriter writer : ChatServer.users) {
                    writer.println(username + ": " + msg);
                }
            }
        } catch (IOException e) {
            System.out.println("Cliente desconectado. Erro: " + e.getMessage());
        } finally {
            if (out != null) {
                ChatServer.users.remove(out);
            }
            System.out.println("Cliente saiu.");
        }
    }
}
