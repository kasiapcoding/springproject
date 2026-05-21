package com.example.springproject.service;

import com.example.springproject.entity.Order;
import com.example.springproject.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("slowOrderService")
@AllArgsConstructor
public class SlowOrderService implements OrderFetchService {

    private final OrderRepository orderRepository;

    @Override
    public List<Order> fetchOrders(){
        return orderRepository.findAllNPlusOne();
    }
}
