package az.itbrains.compitb.controllers;


import az.itbrains.compitb.dtos.brand.BrandCreateDTO;
import az.itbrains.compitb.dtos.brand.BrandHomeDTO;
import az.itbrains.compitb.dtos.brand.BrandUpdateDTO;
import az.itbrains.compitb.payloads.ApiResponse;
import az.itbrains.compitb.services.BrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/brand")
@RequiredArgsConstructor
public class BrandController {


    private final BrandService brandService;


    @GetMapping("/home/all")
    public ResponseEntity<List<BrandHomeDTO>> homeAll(){
        List<BrandHomeDTO> brands = brandService.getHomeBrands();
        return new ResponseEntity<>(brands, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(@RequestBody BrandCreateDTO createDTO){
        ApiResponse create = brandService.createNewBrand(createDTO);
        return new ResponseEntity<>(create, HttpStatus.CREATED);
    }

    @GetMapping("/update/{id}")
    public ResponseEntity<BrandUpdateDTO> updateBrand(@PathVariable Long id){
        BrandUpdateDTO brand = brandService.getUpdatedBrand(id);
        return new ResponseEntity<>(brand, HttpStatus.OK);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateBrand(@PathVariable Long id, @RequestBody BrandUpdateDTO updateDTO){
        ApiResponse response = brandService.updateBrand(id, updateDTO);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteBrand(@PathVariable Long id){
        ApiResponse response = brandService.deleteBrand(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }




}
