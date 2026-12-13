
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

class ThreadClient {
    public Runnable getRunnable() {
        return new Runnable() {
            @Override
            public void run() {
                int port = 5500;
                try {
                    InetAddress address = InetAddress.getByName("localhost");
                    Socket socket = new Socket(address, port);
                    try (
                            PrintWriter toserver = new PrintWriter(socket.getOutputStream(), true);
                            BufferedReader fromServer = new BufferedReader(
                                    new InputStreamReader(socket.getInputStream()));) {
                        toserver.println("hello form the client");
                        String Line = fromServer.readLine();
                        System.out.println(Line);

                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };

    }
}

public class Client {
    public static void main(String[] args) {
        ThreadClient threadclient = new ThreadClient();
        for (int i = 0; i < 100; i++) {
            try {
                Thread thread = new Thread(threadclient.getRunnable());
                thread.start();
            } catch (Exception e) {
                return;
            }

        }
    }
}
