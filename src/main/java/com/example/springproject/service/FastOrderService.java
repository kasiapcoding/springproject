package com.example.springproject.service;

import com.example.springproject.entity.Order;
import com.example.springproject.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("fastOrderService")
//@Primary // This is another way to do this - asking Spring boot to pick this as the primary implementation for the fetchOrders() method;it can be either from FastOrderService or SlowOrderService, but this becomes the primary
@AllArgsConstructor
public class FastOrderService implements OrderFetchService{

    private final OrderRepository orderRepository;

    @Override
    public List<Order> fetchOrders(){
        return orderRepository.findAll();
    }
}
