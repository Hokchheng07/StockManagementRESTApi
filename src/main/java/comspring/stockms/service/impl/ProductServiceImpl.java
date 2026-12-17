package comspring.stockms.service.impl;

import comspring.stockms.dto.ProductResponse;
import comspring.stockms.mapper.ProductMapper;
import comspring.stockms.repository.ProductRepository;
import comspring.stockms.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    private final ProductMapper mapper;

    @Override
    public List<ProductResponse> getAllProducts() {
        return repository.findAll().stream().map(mapper::toProductResponse).toList();
    }

    @Override
    public List<ProductResponse> checkAvailability(boolean status, Integer qty) {



        return repository.findAvailableProducts(status,qty).stream().map(mapper::toProductResponse).toList();
    }
}
