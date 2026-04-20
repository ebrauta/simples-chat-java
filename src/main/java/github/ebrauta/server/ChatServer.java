package github.ebrauta.server;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ChatServer {
    protected static final Set<PrintWriter> users = ConcurrentHashMap.newKeySet();
    public static void main(String[] args) {
        System.out.println("ChatServer iniciado!");
        try (ServerSocket serverSocket = new ServerSocket(12345)) {
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Usuário conectado");
                new Thread(new ClientHandler(socket)).start();
            }
        } catch (IOException e){
           System.err.println(e.getMessage());
        }
    }
}
