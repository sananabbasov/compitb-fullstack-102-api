package az.itbrains.compitb.services;

import az.itbrains.compitb.dtos.brand.BrandCreateDTO;
import az.itbrains.compitb.dtos.brand.BrandHomeDTO;
import az.itbrains.compitb.dtos.brand.BrandUpdateDTO;
import az.itbrains.compitb.models.Brand;
import az.itbrains.compitb.payloads.ApiPayload;
import az.itbrains.compitb.payloads.ApiResponse;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public interface BrandService {
    List<BrandHomeDTO> getHomeBrands();
    ApiResponse createNewBrand(BrandCreateDTO createDTO);
    BrandUpdateDTO getUpdatedBrand(Long id);
    ApiResponse updateBrand(Long id, BrandUpdateDTO updateDTO);
    ApiResponse deleteBrand(Long id);
    Brand findBrandById(Long brandId);
}
