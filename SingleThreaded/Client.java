package SingleThreaded;

import java.io.*;
import java.net.*;

public class Client {
    public void run() throws IOException {
        int port = 8010;
        InetAddress address = InetAddress.getByName("localhost");
        Socket socket = new Socket(address, port);

        PrintWriter toSocket = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        toSocket.println("Hello from the client!");
        String line = fromSocket.readLine();
        System.out.println("Response from server: " + line);
         toSocket.close();
         fromSocket.close();
        socket.close();
    }

    public static void main(String[] args) {
        try {
            new Client().run();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
