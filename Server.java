
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;

public class Server {

    ServerSocket serverSocket;
    Socket socket;

    BufferedReader br;
    PrintWriter out;

    // Constructor
    public Server() {
        try {
            serverSocket = new ServerSocket(7777);
            System.out.println("Server is Ready to accept Connection......");
            System.out.println("Waiting......");
            socket = serverSocket.accept();

            br = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(socket.getOutputStream());

            startReading();
            startWriting();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void startReading() {
        // Thread -> Read Data

        Runnable r1 = () -> {

            try {

                System.out.println("Reader Started...");
                while (!socket.isClosed()) {
                    String msg = br.readLine();
                    if (msg.equals("exit")) {
                        System.out.println("Client Terminated the Chat..");
                        socket.close();
                        break;
                    }

                    System.out.println("Client: " + msg);
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        };

        new Thread(r1).start();
    }

    public void startWriting() {
        // Thread -> Get Data from user and send towards client

        Runnable r2 = () -> {

            try {
                System.out.println("Writer Started...");
                while (!socket.isClosed()) {

                    BufferedReader br1 = new BufferedReader(
                            new InputStreamReader(System.in));

                    String content = br1.readLine();
                    out.println(content);
                    out.flush();

                }

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };

        new Thread(r2).start();
    }

    public static void main(String[] args) {
        System.out.println("Server");

        new Server();
    }
}
