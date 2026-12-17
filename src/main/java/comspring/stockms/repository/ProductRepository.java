package comspring.stockms.repository;

import comspring.stockms.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
        SELECT p
        FROM Product AS p
        WHERE p.isAvailable = :isAvailable AND (SELECT COALESCE(SUM(i.quantity), 0) FROM Inventory AS i WHERE i.product = p) > :quantity
    """)
    List<Product> findAvailableProducts(Boolean isAvailable,
                                        Integer quantity);

}
