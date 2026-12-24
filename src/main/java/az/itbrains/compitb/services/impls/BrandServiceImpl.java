package az.itbrains.compitb.services.impls;

import az.itbrains.compitb.dtos.brand.BrandCreateDTO;
import az.itbrains.compitb.dtos.brand.BrandHomeDTO;
import az.itbrains.compitb.dtos.brand.BrandUpdateDTO;
import az.itbrains.compitb.exceptions.ResourceNotFoundException;
import az.itbrains.compitb.models.Brand;
import az.itbrains.compitb.payloads.ApiPayload;
import az.itbrains.compitb.payloads.ApiResponse;
import az.itbrains.compitb.repositories.BrandRepository;
import az.itbrains.compitb.services.BrandService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;
    private final ModelMapper modelMapper;



    @Override
    public List<BrandHomeDTO> getHomeBrands() {
        List<Brand> brandList = brandRepository.findAll();

        if (!brandList.isEmpty()){
            List<BrandHomeDTO> brands = brandList
                    .stream().map(brand -> modelMapper.map(brand, BrandHomeDTO.class)).toList();
            return brands;
        }
        return List.of();
    }

    @Override
    public ApiResponse createNewBrand(BrandCreateDTO createDTO) {
        try {
            Brand findBrand = brandRepository.findByNameIgnoreCase(createDTO.getName());

            if (findBrand != null){
                return new ApiResponse(false, "This brand already exist");
            }

                Brand brand = new Brand();
                brand.setName(createDTO.getName());
                brand.setDescription(createDTO.getDescription());
                brandRepository.save(brand);
                return new ApiResponse(true, "Brand created successfully");

        }catch (Exception error){
            return  new ApiResponse(false, error.getMessage());
        }

    }

    @Override
    public BrandUpdateDTO getUpdatedBrand(Long id) {
        Brand findBrand = brandRepository.findById(id).orElseThrow();
        if (findBrand != null){
            BrandUpdateDTO brand = modelMapper.map(findBrand,BrandUpdateDTO.class);
            return brand;
        }

        return null;
    }

    @Override
    public ApiResponse updateBrand(Long id, BrandUpdateDTO updateDTO) {
       try {
           Brand findBrand = brandRepository.findById(id).orElseThrow();
           if (findBrand == null){
                return new ApiResponse(false, "Brand with id" + id + " not found");
           }

           findBrand.setName(updateDTO.getName());
           findBrand.setDescription(updateDTO.getDescription());

           brandRepository.save(findBrand);
           return new ApiResponse(true, "Brand updated successfully.");
       }catch (Exception e){
           return new ApiResponse(false, e.getMessage());
       }
    }

    @Override
    public ApiResponse deleteBrand(Long id) {
        try {
            brandRepository.deleteById(id);
            return new ApiResponse(true, "Brand deleted successfully.");
        }catch (Exception e){
            return new ApiResponse(false, e.getMessage());
        }
    }

    @Override
    public Brand findBrandById(Long brandId) {
            Brand brand = brandRepository.findById(brandId).orElseThrow(()-> new ResourceNotFoundException("Brand", brandId));
            return brand;
    }
}
