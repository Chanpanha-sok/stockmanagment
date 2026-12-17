package kh.edu.istad.restapi.model;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

public class stockTreamsaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne
    private Product product;
    @ManyToOne
    private Warhouse warhouse;

    @Column(nullable = false)
    private Integer quantity;

    @Enumerated(EnumType.STRING)
    @Column(length = 10, nullable = false)
    private stockTreamsactionType type;

    @Column(length = 150)
    private String note;

    @Column(length = 50)
    private String reference;

    @Column(nullable = false)
    private Instant createdAt;
}
