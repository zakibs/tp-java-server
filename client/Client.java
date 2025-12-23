package client;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        String host = "localhost";
        int port = 2026;

        try {
            Socket sc = new Socket(host, port);
            System.out.println("Connecté au serveur echo");

            PrintWriter out = new PrintWriter(
                    sc.getOutputStream(), true
            );

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(sc.getInputStream())
            );

            Scanner sa = new Scanner(System.in);
            String message;

            while (true) {
                System.out.print("Vous : ");
                message = sa.nextLine();

                out.println(message);

                String echo = in.readLine();
                System.out.println("Serveur : " + echo);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
