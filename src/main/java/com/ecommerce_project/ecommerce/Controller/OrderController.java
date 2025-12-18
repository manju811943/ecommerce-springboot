package com.ecommerce_project.ecommerce.Controller;

import com.ecommerce_project.ecommerce.DTO.OrderDTO;
import com.ecommerce_project.ecommerce.Entity.Orders;
import com.ecommerce_project.ecommerce.Service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/save-order")
    public ResponseEntity<Orders> saveOrders(@Valid @RequestBody OrderDTO orderDTO){
        Orders orderEntity = new Orders();
        orderEntity.setBillingAddressId(orderDTO.getBillingAddressId());
        orderEntity.setCustomerId(orderDTO.getCustomerId());
        orderEntity.setOrderTrackingNumber(orderDTO.getOrderTrackingNumber());
        orderEntity.setShippingAddressId(orderDTO.getShippingAddressId());
        orderEntity.setStatus(orderDTO.getStatus());
        orderEntity.setTotalPrice(orderDTO.getTotalPrice());
        orderEntity.setTotalQuantity(orderDTO.getTotalQuantity());
        orderEntity.setDateCreated(orderDTO.getDateCreated());
        orderEntity.setLastUpdated(orderDTO.getLastUpdated());

        Orders savedOrder = orderService.saveOrder(orderEntity);
        return ResponseEntity.ok(savedOrder);

    }


}
