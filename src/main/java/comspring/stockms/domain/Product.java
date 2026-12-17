package comspring.stockms.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(
            nullable = false,
            length = 50
    )

    private String name;

    @Column(
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String description;

    @Column(
            nullable = false
    )
    @Positive

    private BigDecimal priceOut;

    @Column(nullable = false)
    @Positive
    private BigDecimal unitPrice;

    @Column(columnDefinition = "TEXT")
    private String skuCode;

    @Column(
            nullable = false
    )
    private Boolean isAvailable;

    private Integer alertQty;

    @ManyToOne
    private Category category;

    @ManyToOne
    private Supplier supplier;

    private String unitOfMeasurement;

    @OneToMany(mappedBy = "product")
    private List<Inventory> inventories;

    @OneToMany(mappedBy = "product")
    private List<StockTransaction> stockTransactions;
}
