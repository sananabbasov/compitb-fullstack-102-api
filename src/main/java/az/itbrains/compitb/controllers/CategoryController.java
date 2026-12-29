package az.itbrains.compitb.controllers;


import az.itbrains.compitb.dtos.brand.BrandUpdateDTO;
import az.itbrains.compitb.dtos.category.*;
import az.itbrains.compitb.payloads.ApiResponse;
import az.itbrains.compitb.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;


    @PostMapping("/create")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    public ResponseEntity<ApiResponse> create(@RequestBody CategoryCreateDTO createDTO){

        ApiResponse result = categoryService.createCategory(createDTO);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    public ResponseEntity<List<CategoryDashboardDTO>> getAll(){
        List<CategoryDashboardDTO> categories = categoryService.getDashboardCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<CategoryFilterDTO>> filter(){
        List<CategoryFilterDTO> categories = categoryService.getFilteredCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/hero")
    public ResponseEntity<List<CategoryHeroDTO>> hero(){
        List<CategoryHeroDTO> categories = categoryService.getHeroCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/nav")
    public ResponseEntity<List<CategoryNavDTO>> nav(){
        List<CategoryNavDTO> categories = categoryService.getNavCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/update/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    public ResponseEntity<CategoryUpdateDTO> updateCategory(@PathVariable Long id){
        CategoryUpdateDTO category = categoryService.getUpdatedCategory(id);
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    public ResponseEntity<ApiResponse> updateCategory(@PathVariable Long id, @RequestBody CategoryUpdateDTO categoryUpdateDTO){
        ApiResponse category = categoryService.updateCategory(id, categoryUpdateDTO);
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<ApiResponse> deleteCategory(@PathVariable Long id){
        ApiResponse response = categoryService.deleteCategory(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
