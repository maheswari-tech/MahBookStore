package com.MahBookStore.backend.entity;


import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;
    private String fullName;
    private Integer age;

    @ElementCollection(fetch = FetchType.EAGER)
    private Set<String> roles; // ROLE_USER, ROLE_ADMIN
}
