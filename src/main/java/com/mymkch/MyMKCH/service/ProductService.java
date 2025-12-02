package com.mymkch.MyMKCH.service;

import com.mymkch.MyMKCH.dto.ProductDTO;
import com.mymkch.MyMKCH.mapper.ProductMapper;
import com.mymkch.MyMKCH.model.Product;
import com.mymkch.MyMKCH.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductDTO getProductById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return productMapper.toProductDTO(product);
    }

    public ProductDTO createProduct(ProductDTO dto) {
        Product product = productMapper.toProduct(dto);
        Product saved = productRepository.save(product);
        return productMapper.toProductDTO(saved);
    }
}
