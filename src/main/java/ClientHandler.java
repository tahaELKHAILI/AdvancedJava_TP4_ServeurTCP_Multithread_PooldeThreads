import java.io.*;
import java.net.Socket;
import java.util.Date;

public class ClientHandler implements Runnable{
    private Socket clientSocket;

    public ClientHandler(Socket clientSocket){
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        try{

            String clientAddress = clientSocket.getLocalAddress().getHostAddress();
            String threadName = Thread.currentThread().getName();
            System.out.println("============================================");
            System.out.println(clientAddress + " connected to server");
            System.out.println("Connection thread: "+ threadName);
            System.out.println("============================================");

            InputStream is = clientSocket.getInputStream();
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);

            OutputStream os = clientSocket.getOutputStream();
            PrintWriter pw = new PrintWriter(os, true);
            String msg = "";

            do{
                pw.println("Enter message:");
                msg = br.readLine();
                MessageDisplay(clientAddress, threadName,msg);
                HandleMessage(msg, pw);
            }while (!msg.equals("bye"));

            clientSocket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private static void MessageDisplay(String clientAddress, String threadName, String msg){
        System.out.println("Client connecté: " + clientAddress);
        System.out.println(threadName);
        System.out.println("Message: " + msg);
    }

    private static void HandleMessage(String msg, PrintWriter pw){
        if(msg.equals("hello")){
            pw.println("Bonjour client!");
        }
        else if(msg.equals("time")){
            pw.println(new Date());
        }
        else if(msg.equals("bye")){
            pw.println("Connection fermée");
        }
        else{
            pw.println("Message reçu: "+ msg);
        }
    }

}
