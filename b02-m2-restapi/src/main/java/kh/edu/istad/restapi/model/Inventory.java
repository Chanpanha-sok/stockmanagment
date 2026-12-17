import jakarta.persistence.*;
import kh.edu.istad.restapi.model.Product;
import kh.edu.istad.restapi.model.Warhouse;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "inventories")
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne
    private Product product;
    @ManyToOne
    private Warhouse warhouse;
    @Column(nullable = false)
    private Integer quantity;

    private Instant checkedAt;
    private Instant updatedAt;


}