package az.itbrains.compitb.controllers;

import az.itbrains.compitb.dtos.product.*;
import az.itbrains.compitb.payloads.ApiPayload;
import az.itbrains.compitb.payloads.ApiResponse;
import az.itbrains.compitb.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;


    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(@Validated @RequestBody ProductCreateDTO productCreateDTO){
        ApiResponse response = productService.createProduct(productCreateDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/bestseller")
    public ResponseEntity<ApiPayload<List<ProductBestSellerDTO>>> bestSeller(){
        ApiPayload<List<ProductBestSellerDTO>> payload = productService.getBestSellers();
        return new ResponseEntity<>(payload, HttpStatus.OK);
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ApiPayload<List<ProductDashboardDTO>>> dashboard(){
        ApiPayload<List<ProductDashboardDTO>> payload = productService.getDashboardProducts();
        return new ResponseEntity<>(payload, HttpStatus.OK);
    }


    @GetMapping("/featured")
    public ResponseEntity<ApiPayload<List<ProductFeaturedDTO>>> featured(){
        ApiPayload<List<ProductFeaturedDTO>> payload = productService.getFeaturedProducts();
        return new ResponseEntity<>(payload, HttpStatus.OK);
    }

    @GetMapping("/new")
    public ResponseEntity<ApiPayload<List<ProductNewDTO>>> newProduct(){
        ApiPayload<List<ProductNewDTO>> payload = productService.getNewProducts();
        return new ResponseEntity<>(payload, HttpStatus.OK);
    }

    @GetMapping("/trend")
    public ResponseEntity<ApiPayload<List<ProductTrendDTO>>> trend(){
        ApiPayload<List<ProductTrendDTO>> payload = productService.getTrendProducts();
        return new ResponseEntity<>(payload, HttpStatus.OK);
    }

    @GetMapping("/update/{id}")
    public ResponseEntity<ApiPayload<ProductUpdateDTO>> update(@PathVariable Long id){
        ApiPayload<ProductUpdateDTO> payload = productService.getUpdatedProduct(id);
        return new ResponseEntity<>(payload, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> update(@PathVariable Long id, @Validated @RequestBody ProductUpdateDTO productUpdateDTO){
        ApiResponse response = productService.updateProduct(id, productUpdateDTO);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @GetMapping("/detail/{id}")
    public ResponseEntity<ApiPayload<ProductDetailDTO>> detail(@PathVariable Long id){
        ApiPayload<ProductDetailDTO> payload = productService.getProductById(id);
        return new ResponseEntity<>(payload, HttpStatus.OK);
    }

}
