package com.ecommerce_project.Ecommerce.Repository;

import com.ecommerce_project.Ecommerce.Repository.Projections.ProductIdProjection;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ecommerce_project.Ecommerce.Entity.Product;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;


@RepositoryRestResource(path = "products", excerptProjection = ProductIdProjection.class)
public interface ProductRepository extends JpaRepository<Product, Integer> {
    Page<Product> findByCategoryId(@Param("id") Long id, Pageable pageable);
    Page<Product> findByNameContainingIgnoreCase(@Param("name") String name, Pageable pageable);

    @Query("SELECT p.unitPrice FROM Product p WHERE (p.sku) ILIKE %:keyword%")
    List<Double> findUnitPriceBySkuContaining(@Param("keyword") String keyword);

}
