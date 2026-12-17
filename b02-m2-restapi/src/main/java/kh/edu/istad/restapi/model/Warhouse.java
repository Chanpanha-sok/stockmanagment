package kh.edu.istad.restapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.Instant;
import java.util.UUID;

public class Warhouse {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false,unique = true,length = 150)
    private String name;

    @Column(nullable = false,length = 150)
    private String locationAddress;

    @Column (length = 150)
    private String locationMap;

    @Column (nullable = false)
    private Instant created;
    private Instant updatedAt;

}
