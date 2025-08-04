package com.ecommerce_project.Ecommerce.Repository;
import com.ecommerce_project.Ecommerce.Entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "orders")
public interface OrderRepository extends JpaRepository<Orders, Integer> {

}
