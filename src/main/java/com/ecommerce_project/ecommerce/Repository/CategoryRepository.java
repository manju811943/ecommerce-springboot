package com.ecommerce_project.ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce_project.ecommerce.Entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

}
