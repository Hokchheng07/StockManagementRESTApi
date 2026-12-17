package comspring.stockms.mapper;


import comspring.stockms.domain.Product;
import comspring.stockms.dto.ProductResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductResponse toProductResponse(Product product);

}
