import java.net.*;

public class Server {

    public static void main(String[] args) {
        int port = 2026;
        ServerSocket sr;
        try{
            sr = new ServerSocket(port);
            System.out.println(" le serveur est en écoute  " );
            Thread t = new Thread(new ClientHandler(sr));
            t.start();
            System.out.println(" le client est connecté " );
        }
        catch (Exception e) {
            e.printStackTrace();

        }
    }
}