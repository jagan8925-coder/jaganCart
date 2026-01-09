package com.jaganCode.jaganCart.controller;

import com.jaganCode.jaganCart.entity.Product;
import com.jaganCode.jaganCart.service.ProductService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = this.productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/page")
    public Map<String,Object> getAllProductsByPage(@RequestParam(defaultValue = "0") int pageNumber , @RequestParam(defaultValue ="5") int pageSize) {
        return this.productService.getAllProductsByPage(pageNumber,pageSize);
    }
    
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return this.productService.getProductById(id);
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam(required = false) String category , @RequestParam(required = false) Double minPrice ,
                                        @RequestParam(required = false) Double maxPrice , @RequestParam(required = false) String keyword,
                                        @RequestParam(required = false) Double ratings){
        return this.productService.searchProducts(category, minPrice , maxPrice , keyword , ratings);
    }
}
