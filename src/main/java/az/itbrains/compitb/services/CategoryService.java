package az.itbrains.compitb.services;

import az.itbrains.compitb.dtos.category.*;
import az.itbrains.compitb.payloads.ApiResponse;

import java.util.List;

public interface CategoryService {
    ApiResponse createCategory(CategoryCreateDTO createDTO);
    List<CategoryDashboardDTO> getDashboardCategories();
    List<CategoryFilterDTO> getFilteredCategories();
    List<CategoryHeroDTO> getHeroCategories();
    List<CategoryNavDTO> getNavCategories();
    CategoryUpdateDTO getUpdatedCategory(Long id);
    ApiResponse updateCategory(Long id, CategoryUpdateDTO categoryUpdateDTO);
    ApiResponse deleteCategory(Long id);
}
