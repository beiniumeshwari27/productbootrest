package com.codegnan.mapper;

import org.mapstruct.Mapper;

import com.codegnan.dto.ProductDto;
import com.codegnan.model.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toDto(Product product);

    Product toEntity(ProductDto productDto);
}
