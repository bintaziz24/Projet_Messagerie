package sn.projet_messagerie.server;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private static final int PORT = 1234;

    // Crée un EntityManagerFactory pour JPA (base "messageriePU")
    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("messageriePU");

    public static void main(String[] args) {
        System.out.println("Serveur démarré sur le port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {
                // Attend une connexion d’un client
                Socket clientSocket = serverSocket.accept();

                // Crée un thread pour gérer ce client
                new Thread(new ClientHandler(clientSocket, emf)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}