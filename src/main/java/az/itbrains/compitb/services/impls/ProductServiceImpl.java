package az.itbrains.compitb.services.impls;

import az.itbrains.compitb.dtos.product.*;
import az.itbrains.compitb.payloads.ApiPayload;
import az.itbrains.compitb.payloads.ApiResponse;
import az.itbrains.compitb.repositories.ProductRepository;
import az.itbrains.compitb.services.BrandService;
import az.itbrains.compitb.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final BrandService brandService;


    @Override
    public ApiResponse createProduct(ProductCreateDTO productCreateDTO) {
        return null;
    }

    @Override
    public ApiPayload<List<ProductBestSellerDTO>> getBestSellers() {
        return null;
    }

    @Override
    public ApiPayload<List<ProductDashboardDTO>> getDashboardProducts() {
        return null;
    }

    @Override
    public ApiPayload<List<ProductFeaturedDTO>> getFeaturedProducts() {
        return null;
    }

    @Override
    public ApiPayload<List<ProductNewDTO>> getNewProducts() {
        return null;
    }

    @Override
    public ApiPayload<List<ProductTrendDTO>> getTrendProducts() {
        return null;
    }

    @Override
    public ApiPayload<ProductTrendDTO> getUpdatedProduct(Long id) {
        return null;
    }

    @Override
    public ApiResponse updateProduct(Long id, ProductUpdateDTO productUpdateDTO) {
        return null;
    }

    @Override
    public ApiPayload<ProductDetailDTO> getProductById(Long id) {
        return null;
    }
}
