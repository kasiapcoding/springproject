package com.example.springproject.service;

import com.example.springproject.entity.Order;

import java.util.List;

public interface OrderFetchService {
    List<Order> fetchOrders();
}