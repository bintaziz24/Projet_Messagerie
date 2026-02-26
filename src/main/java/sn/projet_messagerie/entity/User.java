package sn.projet_messagerie.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    public enum Status {
        ONLINE,
        OFFLINE
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Status status;

    private LocalDateTime dateCreation;

    public User() {}

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.status = Status.OFFLINE;
        this.dateCreation = LocalDateTime.now();
    }

    // Getters & Setters

    public Long getId() { return id; }

    public String getUsername() { return username; }

    public String getPassword() { return password; }

    public Status getStatus() { return status; }

    public LocalDateTime getDateCreation() { return dateCreation; }

    public void setStatus(Status status) { this.status = status; }
}