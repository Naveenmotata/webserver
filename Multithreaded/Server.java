package Multithreaded;

import java.io.*;
import java.net.*;
import java.util.function.Consumer;

public class Server {

    public static Consumer<Socket> getConsumer() {
        return clientSocket -> {
            try {
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true);
                toClient.println("Hello from multithreaded server!");
                toClient.close();
                clientSocket.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }

    public static void main(String[] args) {
        int port = 8010;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            serverSocket.setSoTimeout(10000);
            System.out.println("Server is listing on port " + port);

            Consumer<Socket> handler = getConsumer();

            while (true) {
                Socket client = serverSocket.accept();

                Thread worker = new Thread(() -> handler.accept(client));
                worker.start();
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
