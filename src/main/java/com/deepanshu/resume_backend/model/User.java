package com.deepanshu.resume_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users",uniqueConstraints =  @UniqueConstraint(columnNames = "email"))
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String passwordHash; // null for OAuth-only users

    private String provider; // "local" or "google"

    private boolean enabled = true;
}
