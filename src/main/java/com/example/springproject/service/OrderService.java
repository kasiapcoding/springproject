package com.example.springproject.service;

import com.example.springproject.entity.Order;
import com.example.springproject.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public List<Order> getAllOrdersNPlusOne(){
        return orderRepository.findAllNPlusOne();
    }

    public List<Order> getAllOrdersEntityGraph(){
        return orderRepository.findAll();
    }

    public List<Order> getAllOrdersJoinFetch(){
        return orderRepository.findAllWithJoinFetch();
    }

}
