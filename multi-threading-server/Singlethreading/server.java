package Singlethreading;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

class ServDets {
    public final void run() throws IOException {
        int port = 8080;
        try (ServerSocket socket = new ServerSocket(port)) {
            socket.setSoTimeout(10000);

            try {
                while (true) {
                    try (
                            Socket acceptedCon = socket.accept();
                            PrintWriter toclient = new PrintWriter(acceptedCon.getOutputStream(), true);
                            BufferedReader fromCient = new BufferedReader(
                                    new InputStreamReader(acceptedCon.getInputStream()));) {
                        System.out.println("server is listening");

                        System.out.println("connection request accepted" + acceptedCon.getRemoteSocketAddress());
                        String message = fromCient.readLine();
                        System.out.println("client:" + message);

                        toclient.println("hello from the server");

                    }
                }

            } catch (java.net.SocketTimeoutException e) {
                System.out.println("server ic closed");
            }
        }
    }
}

public class server {

    public static void main(String[] args) {
        ServDets serv = new ServDets();
        try {
            serv.run();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}