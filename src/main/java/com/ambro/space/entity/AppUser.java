package com.ambro.space.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "app_user") // Renamed to avoid reserved keyword 'user'
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "VARCHAR(255)")
    private String userId;

    private String firstName;
    private String lastName;
    private String email;
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    //    private String role; // STUDENT, MENTOR, ADMIN

    private boolean isEnabled = true;
}

