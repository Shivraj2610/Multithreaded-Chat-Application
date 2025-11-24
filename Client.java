import java.net.Socket;
import java.io.*;

public class Client {

    Socket socket;

    BufferedReader br;
    PrintWriter out;

    public Client() {
        try {

            System.out.println("Sending Request to Server...");
            socket = new Socket("127.0.0.1", 7777);
            System.out.println("Connection Done...");

            br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream());

            startReading();
            startWriting();

        } catch (Exception e) {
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
                    if (msg == null || msg.equals("exit")) {
                        System.out.println("Server Terminated the Chat..");
                        socket.close();
                        break;
                    }

                    System.out.println("Server: " + msg);
                }

            } catch (IOException e) {
                System.out.println("Exception happened..");
                // throw new RuntimeException(e);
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
        System.out.println("Client");
        new Client();
    }
}
