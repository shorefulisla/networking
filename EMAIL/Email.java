import java.io.*;
import javax.net.ssl.*;
import java.util.Base64;

public class Email {

    private static DataOutputStream dos;
    private static BufferedReader br;

    public static void main(String[] args) throws Exception {

        String user = "s2210876121@ru.ac.bd";
        String pass = "wnlm bbvb iypa agzb";
        String toEmail = "shorefulislam01732254306@gmail.com";

        String username = Base64.getEncoder()
                .encodeToString(user.getBytes());

        String password = Base64.getEncoder()
                .encodeToString(pass.getBytes());

        SSLSocket socket = (SSLSocket)
                SSLSocketFactory.getDefault()
                .createSocket("smtp.gmail.com", 465);

        dos = new DataOutputStream(socket.getOutputStream());
        br = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        readLine(); // 220

        send("EHLO smtp.gmail.com\r\n");
        readEHLO();

        send("AUTH LOGIN\r\n");
        readLine();

        send(username + "\r\n");
        readLine();

        send(password + "\r\n");
        readLine();

        send("MAIL FROM:<" + user + ">\r\n");
        readLine();

        send("RCPT TO:<" + toEmail + ">\r\n");
        readLine();

        send("DATA\r\n");
        readLine();

        send("FROM: " + user + "\r\n");
        send("TO: " + toEmail + "\r\n");
        send("Subject: Send Test Email\r\n");
        send("\r\n");

        send("Typing the sending message Here........\r\n");
        send(".\r\n");
        readLine();

        send("QUIT\r\n");
        readLine();

        socket.close();
    }

    private static void send(String s) throws Exception {
        dos.writeBytes(s);
        dos.flush();
        System.out.print("CLIENT: " + s);
    }

    private static void readLine() throws Exception {
        String line = br.readLine();

        if (line == null) {
            throw new RuntimeException("Server closed connection");
        }

        System.out.println("SERVER: " + line);
    }

    private static void readEHLO() throws Exception {
        String line;

        while ((line = br.readLine()) != null) {
            System.out.println("SERVER: " + line);

            if (line.length() > 3 && line.charAt(3) == ' ')
                break;
        }
    }
}