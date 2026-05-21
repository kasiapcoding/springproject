package com.example.springproject.controller;


import com.example.springproject.entity.Order;
import com.example.springproject.service.OrderFetchService;
import com.example.springproject.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Autowired
    @Qualifier("slowOrderService")  //Here we say that the implementation is the slowOrderService. This one takes priority and overrides the @Primary even if we assign the fastOrderService as the Primary.
    private OrderFetchService orderFetchService;

    @GetMapping("/nplusone")
    public List<Order> getNPlusOne(){
        return orderService.getAllOrdersNPlusOne();
    }

    @GetMapping("/entityGraph")
    public List<Order> getEntityGraph(){
        return orderService.getAllOrdersEntityGraph();
    }

    @GetMapping("/joinFetch")
    public List<Order> getJoinFetch(){
        return orderService.getAllOrdersJoinFetch();
    }

    @GetMapping("/fetchOrder")
    public List<Order> fetchOrderController(){
        return orderFetchService.fetchOrders();
    }
}
