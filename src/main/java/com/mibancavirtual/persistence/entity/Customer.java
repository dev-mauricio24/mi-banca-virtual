package com.mibancavirtual.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "customers")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long id;
    @Column(name = "first_name", nullable = false)
    private String firstName;
    @Column(name = "last_name", nullable = false)
    private String lastName;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(name = "document_type", nullable = false)
    private String documentType;
    @Column(unique = true, nullable = false)
    private String document;
    @Column(unique = true, nullable = false)
    private String phone;
    @Column(nullable = false)
    private String address;

    // Relación inversa: NO es propietaria, solo referencia
    @OneToOne(mappedBy = "customer", fetch = FetchType.LAZY)
    private User user;
}
