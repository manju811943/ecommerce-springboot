package com.ecommerce_project.ecommerce.Controller;
import com.ecommerce_project.ecommerce.Entity.Category;
import com.ecommerce_project.ecommerce.Entity.Product;
import com.ecommerce_project.ecommerce.Repository.CategoryRepository;
import com.ecommerce_project.ecommerce.Repository.ProductRepository;
import com.ecommerce_project.ecommerce.Service.ProductService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
//@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductService productService;
    
    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping("/product-category")
    public List<Category> getProductCategory(){
    	return categoryRepository.findAll();
    }

    @GetMapping("/price-by-keyword")
    public ResponseEntity<Integer> getUnitPriceForBooks(@RequestParam String item) {
        logger.info("on getUnitPriceForBooks => {}", item);

        Integer avg = productService.findUnitPriceBySkuContaining(item);
        return ResponseEntity.ok(avg);
    }




}
