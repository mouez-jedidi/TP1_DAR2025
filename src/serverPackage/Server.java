package serverPackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(8012)) {
            System.out.println("Serveur en attente de connexion...");
            Socket socket = server.accept();
            System.out.println("Client connecté  ");
            InputStream in  = socket.getInputStream();
            int n=in.read();
            System.out.println("le serveur a recoit "+n+" de  client ");
            n*=5;
            OutputStream c = socket.getOutputStream();
    		c.write(n);
    		System.out.println("le serveur a envoyer "+n+" a client ");
            
            socket.close();
            
        } catch (IOException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}

