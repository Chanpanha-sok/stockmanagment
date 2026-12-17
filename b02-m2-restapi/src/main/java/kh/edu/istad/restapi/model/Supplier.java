package kh.edu.istad.restapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.Instant;
import java.util.UUID;

public class Supplier {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @Column(nullable = false,unique = true,length = 100)
    private String name;

    @Column(nullable = false,unique = true,length = 12)
    private String phoneNumber;

    @Column(nullable = false, unique = true,length = 40)
    private String email;

    @Column(length = 150)
    private String address;

    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;
}
