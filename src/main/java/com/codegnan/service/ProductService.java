package com.codegnan.service;

import java.util.List;

import com.codegnan.dto.ProductDto;

public interface ProductService {

    ProductDto saveProduct(ProductDto productDto);

    ProductDto findByProductId(Long productId);

    List<ProductDto> findAllProducts();

    ProductDto updateProduct(Long productId, ProductDto productDto);

    void deleteByProductId(Long productId);

    List<ProductDto> saveAllProducts(List<ProductDto> productDtos);
}
