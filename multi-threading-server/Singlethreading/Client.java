package Singlethreading;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

class ClientDets {
    public final void run() throws UnknownHostException, IOException {
        int port = 8080;
        InetAddress address = InetAddress.getByName("localhost");
        Socket socket = new Socket(address, port);
        PrintWriter toserver = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        toserver.println("hello form the client");
        String Line = fromServer.readLine();
        System.out.println(Line);
        toserver.close();
        fromServer.close();
        socket.close();

    }
}

public class Client {
    public static void main(String[] args) {
        ClientDets dets = new ClientDets();
        try {
            dets.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
