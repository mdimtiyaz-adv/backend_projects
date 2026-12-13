
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

class Consume {
    public static Consumer<Socket> getConsumer() {
        return (clientSocket) -> {
            try (PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true);
                    BufferedReader fromCient = new BufferedReader(
                            new InputStreamReader(clientSocket.getInputStream()));) {
                toClient.println("hello from the server");
                String message = fromCient.readLine();
                System.out.println("from client:" + message);
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        };
    }
}

public class Server {
    public static void main(String[] args) {

        int port = 5500;
        try {
            ServerSocket socket = new ServerSocket(port);
            socket.setSoTimeout(10000);
            System.out.println("server is listening" + port);
            while (true) {
                Socket acceptCon = socket.accept();
                Thread thread = new Thread(() -> Consume.getConsumer().accept(acceptCon));
                thread.start();

            }
        } catch (java.net.SocketTimeoutException e) {
            System.out.println("server is closed");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
