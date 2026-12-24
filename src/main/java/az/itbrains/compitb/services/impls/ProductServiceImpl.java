package az.itbrains.compitb.services.impls;

import az.itbrains.compitb.dtos.product.*;
import az.itbrains.compitb.exceptions.ResourceNotFoundException;
import az.itbrains.compitb.models.Brand;
import az.itbrains.compitb.models.Product;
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
        try {

            Product findProduct = productRepository.findByBarcodeIgnoreCase(productCreateDTO.getBarcode());
            if (findProduct != null){
                throw new Exception("Bu barcode artiq movcuddur");
            }

            Product product = new Product();

            product.setName(productCreateDTO.getName());
            product.setDescription(productCreateDTO.getDescription());
            product.setPrice(productCreateDTO.getPrice());
            product.setDiscountPrice(productCreateDTO.getDiscountPrice());
            product.setQuantity(productCreateDTO.getQuantity());
            product.setBarcode(productCreateDTO.getBarcode());
            Brand brand = brandService.findBrandById(productCreateDTO.getBrandId());
            product.setBrand(brand);

            productRepository.save(product);

            return new ApiResponse(true, "Product created successfully");

        }catch (Exception e){
            return new ApiResponse(false, e.getMessage());
        }
    }

    @Override
    public ApiPayload<List<ProductBestSellerDTO>> getBestSellers() {
        return null;
    }

    @Override
    public ApiPayload<List<ProductDashboardDTO>> getDashboardProducts() {
        List<Product> productList = productRepository.findAll();
        List<ProductDashboardDTO> products = productList.stream()
                .map(product -> modelMapper.map(product, ProductDashboardDTO.class)).toList();
        return new ApiPayload<>(true, products);
    }

    @Override
    public ApiPayload<List<ProductFeaturedDTO>> getFeaturedProducts() {
        List<Product> productList = productRepository.findTop4ByDeleteFalseAndFeaturedTrueOrderByIdDesc();
        List<ProductFeaturedDTO> products = productList.stream()
                .map(product -> modelMapper.map(product, ProductFeaturedDTO.class)).toList();
        return new ApiPayload<>(true, products);
    }

    @Override
    public ApiPayload<List<ProductNewDTO>> getNewProducts() {
        List<Product> productList = productRepository.findTop4ByDeleteFalseOrderByIdDesc();
        List<ProductNewDTO> products = productList.stream()
                .map(product -> modelMapper.map(product, ProductNewDTO.class)).toList();
        return new ApiPayload<>(true, products);
    }

    @Override
    public ApiPayload<List<ProductTrendDTO>> getTrendProducts() {
        List<Product> productList = productRepository.findTop4ByDeleteFalseAndTrendTrueOrderByIdDesc();
        List<ProductTrendDTO> products = productList.stream()
                .map(product -> modelMapper.map(product, ProductTrendDTO.class)).toList();
        return new ApiPayload<>(true, products);
    }

    @Override
    public ApiPayload<ProductUpdateDTO> getUpdatedProduct(Long id) {
        try {
            Product findProduct = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", id));
            ProductUpdateDTO product = modelMapper.map(findProduct, ProductUpdateDTO.class);
            return new ApiPayload<>(true, product);
        }catch (Exception e){
            return new ApiPayload<>(false, null);
        }
    }

    @Override
    public ApiResponse updateProduct(Long id, ProductUpdateDTO productUpdateDTO) {
        try {
            Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", id));

            product.setName(productUpdateDTO.getName());
            product.setDescription(productUpdateDTO.getDescription());
            product.setPrice(productUpdateDTO.getPrice());
            product.setDiscountPrice(productUpdateDTO.getDiscountPrice());
            product.setQuantity(productUpdateDTO.getQuantity());
            product.setBarcode(productUpdateDTO.getBarcode());
            Brand brand = brandService.findBrandById(productUpdateDTO.getBrandId());
            product.setBrand(brand);

            productRepository.save(product);

            return new ApiResponse(true, "Product updated successfully");
        }catch (Exception e){
            return new ApiResponse(false, e.getMessage());
        }
    }

    @Override
    public ApiPayload<ProductDetailDTO> getProductById(Long id) {
        try {
            Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", id));
            ProductDetailDTO productDetailDTO = modelMapper.map(product, ProductDetailDTO.class);
            return new ApiPayload<>(true, productDetailDTO);
        }catch (Exception e){
            return new ApiPayload<>(false, e.getMessage());
        }
    }
}
