package edu.icet.ecom.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "roles")
@Data
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(unique = true, nullable = false)
    private ERole name;

    public enum ERole {
        ROLE_ADMIN, ROLE_WORKER, ROLE_DRIVER, ROLE_CUSTOMER
    }
}