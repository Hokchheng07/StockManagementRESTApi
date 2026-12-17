package comspring.stockms.service;

import comspring.stockms.dto.ProductResponse;

import java.util.List;

public interface ProductService {
    List<ProductResponse> getAllProducts();

    List<ProductResponse> checkAvailability(boolean status, Integer qty);
}
