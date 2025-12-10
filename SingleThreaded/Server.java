package SingleThreaded;

import java.io.*;
import java.net.*;

public class Server {
    public void run() {
        int port = 8010;

        try (ServerSocket socket = new ServerSocket(port)) {
            socket.setSoTimeout(10000);

            while (true) {
                System.out.println("Server listening on port " + port);
                Socket clientSocket = socket.accept();

                System.out.println("Client connected: " + clientSocket.getRemoteSocketAddress());

                BufferedReader fromClient =
                        new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

                PrintWriter toClient =
                        new PrintWriter(clientSocket.getOutputStream(), true);


                String msg = fromClient.readLine();
                System.out.println("Client says: " + msg);


                toClient.println("Hello from the server!");
                toClient.close();
                fromClient.close();

                clientSocket.close();
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
