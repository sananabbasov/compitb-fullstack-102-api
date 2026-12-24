package az.itbrains.compitb.services;

import az.itbrains.compitb.dtos.product.*;
import az.itbrains.compitb.payloads.ApiPayload;
import az.itbrains.compitb.payloads.ApiResponse;

import java.util.List;

public interface ProductService {
    ApiResponse createProduct(ProductCreateDTO productCreateDTO);

    ApiPayload<List<ProductBestSellerDTO>> getBestSellers();

    ApiPayload<List<ProductDashboardDTO>> getDashboardProducts();

    ApiPayload<List<ProductFeaturedDTO>> getFeaturedProducts();

    ApiPayload<List<ProductNewDTO>> getNewProducts();

    ApiPayload<List<ProductTrendDTO>> getTrendProducts();

    ApiPayload<ProductUpdateDTO> getUpdatedProduct(Long id);

    ApiResponse updateProduct(Long id, ProductUpdateDTO productUpdateDTO);

    ApiPayload<ProductDetailDTO> getProductById(Long id);
}
