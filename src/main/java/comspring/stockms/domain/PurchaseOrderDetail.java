package comspring.stockms.domain;


import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="purchase_order_detail")
public class PurchaseOrderDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(
            nullable = false
    )
    @Positive
    private Integer quantity;

    @Column(
            nullable = false
    )
    @Positive
    private BigDecimal price;

    @ManyToOne
    private PurchaseOrder purchaseOrder;
}
