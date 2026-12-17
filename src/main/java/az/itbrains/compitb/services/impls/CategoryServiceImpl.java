package az.itbrains.compitb.services.impls;

import az.itbrains.compitb.dtos.category.*;
import az.itbrains.compitb.payloads.ApiResponse;
import az.itbrains.compitb.repositories.CategoryRepository;
import az.itbrains.compitb.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;


    @Override
    public ApiResponse createCategory(CategoryCreateDTO createDTO) {
        return null;
    }

    @Override
    public List<CategoryDashboardDTO> getDashboardCategories() {
        return List.of();
    }

    @Override
    public List<CategoryFilterDTO> getFilteredCategories() {
        return List.of();
    }

    @Override
    public List<CategoryHeroDTO> getHeroCategories() {
        return List.of();
    }

    @Override
    public List<CategoryNavDTO> getNavCategories() {
        return List.of();
    }

    @Override
    public CategoryUpdateDTO getUpdatedCategory(Long id) {
        return null;
    }

    @Override
    public ApiResponse updateCategory(Long id, CategoryUpdateDTO categoryUpdateDTO) {
        return null;
    }

    @Override
    public ApiResponse deleteCategory(Long id) {
        return null;
    }
}
