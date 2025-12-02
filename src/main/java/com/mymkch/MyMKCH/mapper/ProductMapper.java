package com.mymkch.MyMKCH.mapper;

import com.mymkch.MyMKCH.dto.ProductDTO;
import com.mymkch.MyMKCH.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductDTO toProductDTO(Product product);
    Product toProduct(ProductDTO productDTO);
}
