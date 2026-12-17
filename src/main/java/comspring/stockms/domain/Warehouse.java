package comspring.stockms.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "warehouse")
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(
            nullable = false, length = 100
    )
    private String name;

    @Column(
            nullable = false, length = 150
    )
    private String locationAddress;

    @Column(
            nullable = false, length = 150
    )
    private String locationMap;

    @Column(nullable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @OneToMany(mappedBy = "warehouse")
    private List<Inventory> inventories;

    @OneToMany(mappedBy = "warehouse")
    private List<StockTransaction> stockTransactions;

    @OneToMany(mappedBy = "warehouse")
    private List<PurchaseOrder> purchaseOrders;
}
