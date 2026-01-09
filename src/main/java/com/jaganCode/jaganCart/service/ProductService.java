package com.jaganCode.jaganCart.service;

import com.jaganCode.jaganCart.entity.Product;
import com.jaganCode.jaganCart.repository.ProductRepository;
import com.jaganCode.jaganCart.spec.ProductSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts(){
        List<Product> products = this.productRepository.findAll();
        return products;
    }

    public Map<String, Object> getAllProductsByPage(int pageNumber , int pageSize){
        PageRequest pageRequest = PageRequest.of(pageNumber,pageSize);
        Page<Product> products = this.productRepository.findAll(pageRequest);
        Map<String , Object> response = new HashMap<>();
        response.put("products",products.getContent());
        response.put("currentPage",products.getNumber());
        response.put("totalItems",products.getTotalElements());
        response.put("totalPages",products.getTotalPages());
        return response;
    }

    public Product getProductById(Long productId){
        return this.productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product Not Found"));
    }

    public List<Product> searchProducts(String category , Double minPrice , Double maxPrice , String keyword , Double ratings){
        Specification<Product> spec = Specification.where(ProductSpecification.hasCategory(category)).
                and(ProductSpecification.hasPriceBetween(minPrice,maxPrice)).
                and(ProductSpecification.hasKeyword(keyword).
                and(ProductSpecification.ratingsGreaterThan(ratings)));
        return productRepository.findAll(spec);
    }


}
