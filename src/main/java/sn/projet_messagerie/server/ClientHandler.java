package sn.projet_messagerie.server;

import jakarta.persistence.*;
import sn.projet_messagerie.entity.User;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private Socket socket;
    private EntityManagerFactory emf;

    public ClientHandler(Socket socket, EntityManagerFactory emf) {
        this.socket = socket;
        this.emf = emf;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            String line = in.readLine();

            if (line != null && line.startsWith("LOGIN")) {
                String[] parts = line.split(" ");
                String username = parts[1];
                String password = parts[2];

                EntityManager em = emf.createEntityManager();

                try {
                    // Cherche l'utilisateur dans la base
                    TypedQuery<User> query = em.createQuery(
                            "SELECT u FROM User u WHERE u.username = :username",
                            User.class
                    );
                    query.setParameter("username", username);
                    User user = query.getSingleResult();

                    // Vérifie le mot de passe
                    if (user.getPassword().equals(password)) {
                        // Passe le statut à ONLINE
                        em.getTransaction().begin();
                        user.setStatus(User.Status.ONLINE);
                        em.getTransaction().commit();

                        out.println("SUCCESS");
                    } else {
                        out.println("ERROR");
                    }

                } catch (NoResultException e) {
                    out.println("ERROR"); // utilisateur inexistant
                } finally {
                    em.close();
                }
            }

            // Ferme le socket du client
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}