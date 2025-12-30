package com.codegnan.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.codegnan.dto.ProductDto;
import com.codegnan.exception.ProductAlreadyExistsException;
import com.codegnan.exception.ProductNotFoundException;

import com.codegnan.mapper.ProductMapper;
import com.codegnan.model.Product;
import com.codegnan.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    private static final Logger log =
            LoggerFactory.getLogger(ProductServiceImpl.class);

    public ProductServiceImpl(ProductRepository productRepository,
                              ProductMapper productMapper) {
        super();
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public ProductDto saveProduct(ProductDto productDto) {
        log.info("Saving Product with name {}", productDto.getName());
        Optional<Product> existingProduct =
                productRepository.findByName(productDto.getName());
        if (existingProduct.isPresent()) {
            throw new ProductAlreadyExistsException(
                    "Product with name already exists: " + productDto.getName());
        }
        Product product = productMapper.toEntity(productDto);
        Product savedProduct = productRepository.save(product);
        return productMapper.toDto(savedProduct);
    }

    @Override
    public ProductDto findByProductId(Long productId) {
        log.info("Fetching product by id {}", productId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found in Db " + productId));
        return productMapper.toDto(product);
    }

    @Override
    public List<ProductDto> findAllProducts() {
        log.info("Fetching all products");
        return productRepository.findAll().stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDto updateProduct(Long productId, ProductDto productDto) {
        log.info("Updating Product id {}", productId);
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product Not Found In Db " + productId));

        existingProduct.setName(productDto.getName());
        existingProduct.setDescription(productDto.getDescription());
        existingProduct.setPrice(productDto.getPrice());
        existingProduct.setStock(productDto.getStock());

        Product updatedProduct = productRepository.save(existingProduct);
        return productMapper.toDto(updatedProduct);
    }

    @Override
    public void deleteByProductId(Long productId) {
        log.warn("Deleting Product with id {}", productId);
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product Not Found In Db " + productId));
        productRepository.deleteById(productId);
    }

    @Override
    public List<ProductDto> saveAllProducts(List<ProductDto> productDtos) {
        log.info("Saving {} products in bulk", productDtos.size());
        for (ProductDto dto : productDtos) {
            Optional<Product> existingProduct =
                    productRepository.findByName(dto.getName());
            if (existingProduct.isPresent()) {
                throw new ProductAlreadyExistsException(
                        "Product with name already exists " + dto.getName());
            }
        }
        List<Product> products = productDtos.stream()
                .map(productMapper::toEntity)
                .collect(Collectors.toList());
        List<Product> savedProducts = productRepository.saveAll(products);
        return savedProducts.stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }
}