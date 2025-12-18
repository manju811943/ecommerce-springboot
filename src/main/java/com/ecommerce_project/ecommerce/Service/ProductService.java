package com.ecommerce_project.ecommerce.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ecommerce_project.ecommerce.Repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    public int findUnitPriceBySkuContaining(String item){
    	 logger.info("on findUnitPriceBySkuContaining => {}", item);
        List<Double> prices = this.productRepository.findUnitPriceBySkuContaining(item);
        int avg = (int) prices.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
        return avg;

    }
}
