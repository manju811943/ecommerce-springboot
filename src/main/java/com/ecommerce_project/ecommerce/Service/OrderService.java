package com.ecommerce_project.ecommerce.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce_project.ecommerce.Entity.Orders;
import com.ecommerce_project.ecommerce.Repository.OrderRepository;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Orders saveOrder(Orders order){
        return orderRepository.save(order);
    };

    public List<Orders> getOrder(){
        return this.orderRepository.findAll();
    }
}
