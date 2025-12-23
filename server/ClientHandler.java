import java.io.*;
import java.net.*;

public class ClientHandler extends Thread {
    private ServerSocket sr;
    private Socket sc;
    private int nbrclient = 1;
    public ClientHandler(ServerSocket s1) {
        this.sr = s1;
    }
    public void run(){
        try{
            sc= sr.accept();
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(sc.getInputStream())
            );

            PrintWriter out = new PrintWriter(
                    sc.getOutputStream(), true
            );

            String message;

            
            while ((message = in.readLine()) != null) {
                System.out.println("Reçu : " + message);
                out.println(message); 
            }

            nbrclient++;
            System.out.println("Nombre de clients connectés : " + nbrclient);
            sc.close();
            System.out.println("Client déconnecté");
        }
        catch(IOException e){
            e.printStackTrace();
        }

    }
}
