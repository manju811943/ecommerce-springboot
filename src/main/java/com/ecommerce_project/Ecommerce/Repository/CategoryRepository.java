package com.ecommerce_project.Ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce_project.Ecommerce.Entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

}
