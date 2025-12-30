package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.dto.ProductDto;
import com.codegnan.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final Logger log =
            LoggerFactory.getLogger(ProductController.class);

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /* ============================
       CREATE PRODUCT
       ============================ */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new product")
    public ProductDto createProduct(@Valid @RequestBody ProductDto productDto) {
        log.info("Creating product with name: {}", productDto.getName());
        return productService.saveProduct(productDto);
    }

    /* ============================
       GET PRODUCT BY ID
       ============================ */
    @GetMapping("/{productId}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Get product by ID")
    public ProductDto getProduct(@PathVariable Long productId) {
        log.info("Fetching product with id: {}", productId);
        return productService.findByProductId(productId);
    }

    /* ============================
       GET ALL PRODUCTS
       ============================ */
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Get all products")
    public List<ProductDto> getAllProducts() {
        log.info("Fetching all products");
        return productService.findAllProducts();
    }

    /* ============================
       UPDATE PRODUCT
       ============================ */
    @PutMapping("/{productId}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Update product by ID")
    public ProductDto updateProduct(
            @PathVariable Long productId,
            @Valid @RequestBody ProductDto productDto) {
        log.info("Updating product with id: {}", productId);
        return productService.updateProduct(productId, productDto);
    }

    /* ============================
       DELETE PRODUCT
       ============================ */
    @DeleteMapping("/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete product by ID")
    public void deleteProduct(@PathVariable Long productId) {
        log.info("Deleting product with id: {}", productId);
        productService.deleteByProductId(productId);
    }

    /* ============================
       BULK CREATE PRODUCTS
       ============================ */
    @PostMapping("/bulk")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create multiple products")
    public List<ProductDto> createProducts(
            @RequestBody List<@Valid ProductDto> productDtos) {
        log.info("Creating {} products in bulk", productDtos.size());
        return productService.saveAllProducts(productDtos);
    }
}