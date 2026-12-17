package comspring.stockms.service;

import comspring.stockms.dto.CategoryResponse;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CategoryService
{
    CategoryResponse updateCategoryIconById(Integer id, String icon);

    List<CategoryResponse> getAllCategoriesBySort(String name, Sort sort);

    List<CategoryResponse> getAllCateogry();
}
