import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.util.Base64;

import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import java.net.*;

public class practice {
    private static DataOutputStream dos;
    private static BufferedReader  br;
    public static void main(String [] args) throws Exception{
        
        String user ="s2210876121@ru.ac.bd";
        String pass="wnlm bbvb iypa agzb";
        String  toEmail="shorefulislam01732254306@gmail.com";

        String username=Base64.getEncoder().encodeToString(user.getBytes());
        String password=Base64.getEncoder().encodeToString(pass.getBytes());

        SSLSocket socket=(SSLSocket) SSLSocketFactory.getDefault().createSocket("smtp.gmail.com",465);

        dos=new DataOutputStream(socket.getOutputStream());
        br =new BufferedReader(new InputStreamReader(socket.getInputStream()));
        
        readLine();
        send("EHLO smtp.gmail.com\r\n");
        readEHLO();

        send ("AUTH LOGIN \r\n");
        readLine();

        send(username +"\r\n");
        readLine();
        send(password +"\r\n");
         readLine();

        send("MAIL From:<"+ user + ">\r\n");
        readLine();
        send("RCPT To <"+ toEmail + ">\r\n");
        readLine();

        send("DATA\r\n");
        readLine();


        send("FROM :"+ user +"\r\n");
        send("TO :"+ toEmail +"\r\n");
        send("subject :\r\n");
        send("\r\n");
        send("This is the acutal content of the email \r\n");
        send(".\r\n");
        readLine();

        send("QUIT\r\n");
        readLine();
        socket.close();

    }
    private static void send(String s)throws Exception{
        dos.writeBytes(s);
        dos.flush();
        System.out.println("client : "+ s);
    }
    private static void readLine()throws Exception{
        String line ;
        line =br.readLine();
        if(line==null)
        {
            throw new RuntimeException("close server ");
        }
        System.out.println("server :" + line);
    }
    private static void readEHLO()throws Exception{
        String line ;
        while ((line = br.readLine())!=null) {
            System.out.println("server "+line);
            if(line.length()>3 && line.charAt(3)==' ')
            {
                break;
            }
            
        }
    }
}
