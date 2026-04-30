package pvs;
import java.io.*;
import java.net.*;
import java.time.LocalDateTime;

public class Server {
    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(7777);
        System.out.println("Server started... Waiting for client");

        Socket socket = serverSocket.accept();
        System.out.println("Client connected!");

        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        String clientMsg;

        while (true) {

            clientMsg = dis.readUTF();
            System.out.println("Client: " + clientMsg);

            if (clientMsg.equalsIgnoreCase("HI")) {
                dos.writeUTF("Hello");
            }

            else if (clientMsg.equalsIgnoreCase("Date")) {
                dos.writeUTF(java.time.LocalDate.now().toString());
            }

            else if (clientMsg.equalsIgnoreCase("Time")) {
                dos.writeUTF(java.time.LocalTime.now().toString());
            }

            else if (clientMsg.equalsIgnoreCase("IP")) {
                dos.writeUTF(InetAddress.getLocalHost().getHostAddress());
            }

            else if (clientMsg.equalsIgnoreCase("exit")) {
                dos.writeUTF("Connection closed");
                break;
            }

            else {
                dos.writeUTF("Invalid Command");
            }

            dos.flush();
        }

        dis.close();
        dos.close();
        socket.close();
        serverSocket.close();

        System.out.println("Server closed.");
    }
}