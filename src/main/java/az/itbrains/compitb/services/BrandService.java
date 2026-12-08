package az.itbrains.compitb.services;

import az.itbrains.compitb.dtos.brand.BrandCreateDTO;
import az.itbrains.compitb.dtos.brand.BrandHomeDTO;
import az.itbrains.compitb.dtos.brand.BrandUpdateDTO;

import java.util.List;

public interface BrandService {
    List<BrandHomeDTO> getHomeBrands();
    BrandCreateDTO createNewBrand(BrandCreateDTO createDTO);
    BrandUpdateDTO getUpdatedBrand(Long id);
    BrandUpdateDTO updateBrand(Long id, BrandUpdateDTO updateDTO);
    void deleteBrand(Long id);
}
