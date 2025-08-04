package com.ecommerce_project.Ecommerce.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce_project.Ecommerce.Entity.Orders;
import com.ecommerce_project.Ecommerce.Repository.OrderRepository;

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
