package comspring.stockms.mapper;


import comspring.stockms.domain.Category;
import comspring.stockms.dto.CategoryResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring" )

public interface CategoryMapper {

    CategoryResponse toCategoryResponse(Category category);


}
