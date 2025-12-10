package Multithreaded;

import java.io.*;
import java.net.*;

public class Client {

    public static Runnable getRunnable() {
        return () -> {
            try {
                Socket socket = new Socket("localhost", 8010);

                BufferedReader fromServer = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                );

                String response = fromServer.readLine();
                fromServer.close();
                System.out.println("Client[" + Thread.currentThread().getName() + "] Received: " + response);

                socket.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }

    public static void main(String[] args) {
        for (int i = 0; i < 6000000; i++) {
            Thread thread = new Thread(getRunnable());
            thread.start();
        }
    }
}
