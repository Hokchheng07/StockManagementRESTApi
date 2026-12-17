package comspring.stockms.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "supplier")
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(
            nullable = false, unique = true, length = 100
    )
    private String name;

    @Column(
            nullable = false, unique = true
    )

    private String email;

    @Column(
            nullable = false, unique = true, length = 12
    )
    private String phoneNumber;

    @Column(
            length = 40
    )
    private String address;

    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;

    @OneToMany(mappedBy = "supplier")
    private List<Product> products;

    @OneToMany(mappedBy = "supplier")
    private List<PurchaseOrder> purchaseOrders;

}
