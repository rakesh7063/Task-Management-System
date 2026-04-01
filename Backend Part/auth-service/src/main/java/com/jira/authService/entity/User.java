package com.jira.authService.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   private String name;

   @Column(unique = true)
   private String email;

   private String password;

   @Enumerated(EnumType.STRING)
   private Role role;

   private String designation;   // e.g. Developer, Manager
    private String department;    // e.g. Backend, QA

    private Boolean isActive = true;

    private LocalDateTime createdAt = LocalDateTime.now();
}
