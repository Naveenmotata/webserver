package ThreadPool;

import java.io.*;
import java.net.*;
import java.util.concurrent.*;
import java.util.function.Consumer;

public class Server {

    private final ExecutorService threadPool;

    public Server(int poolSize) {
        this.threadPool = Executors.newFixedThreadPool(poolSize);
    }

    public void handleClient(Socket clientSocket) {
        try {
            PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true);
            toClient.println("Hello from thread pool server!");
            clientSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Consumer<Socket> getConsumer(Server server) {
        return clientSocket -> server.handleClient(clientSocket);
    }

    public static void main(String[] args) {
        int port = 8010;
        int poolSize = 10;

        Server server = new Server(poolSize);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is listening on port " + port);

            Consumer<Socket> handler = getConsumer(server);

            while (true) {
                Socket client = serverSocket.accept();
                server.threadPool.submit(() -> handler.accept(client));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
