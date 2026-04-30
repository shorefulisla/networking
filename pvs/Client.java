package pvs;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 7777);

        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        DataInputStream dis = new DataInputStream(socket.getInputStream());

        Scanner sc = new Scanner(System.in);

        String msg, response;

        System.out.println("Type: HI / Date / Time / IP / exit");

        while (true) {

            System.out.print("Client: ");
            msg = sc.nextLine();

            dos.writeUTF(msg);
            dos.flush();

            response = dis.readUTF();
            System.out.println("Server: " + response);

            if (msg.equalsIgnoreCase("exit")) {
                break;
            }
        }

        sc.close();
        dos.close();
        dis.close();
        socket.close();

        System.out.println("Client closed.");
    }
}