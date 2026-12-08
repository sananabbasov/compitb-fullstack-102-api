package az.itbrains.compitb.services.impls;

import az.itbrains.compitb.dtos.brand.BrandCreateDTO;
import az.itbrains.compitb.dtos.brand.BrandHomeDTO;
import az.itbrains.compitb.dtos.brand.BrandUpdateDTO;
import az.itbrains.compitb.models.Brand;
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
    public BrandCreateDTO createNewBrand(BrandCreateDTO createDTO) {

        Brand findBrand = brandRepository.findByNameInIgnoreCase(createDTO.getName());
        if (findBrand == null){
            Brand brand = new Brand();
            brand.setName(createDTO.getName());
            brand.setDescription(createDTO.getDescription());
            brandRepository.save(brand);
            return createDTO;
        }
        return null;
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
    public BrandUpdateDTO updateBrand(Long id, BrandUpdateDTO updateDTO) {
        Brand findBrand = brandRepository.findById(id).orElseThrow();
        if (findBrand != null){

            findBrand.setName(updateDTO.getName());
            findBrand.setDescription(updateDTO.getDescription());

            brandRepository.save(findBrand);
            return updateDTO;
        }
        return null;
    }

    @Override
    public void deleteBrand(Long id) {
        brandRepository.deleteById(id);
    }
}
