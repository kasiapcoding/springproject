package com.example.springproject.service;


import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
//@AllArgsConstructor
public class ServiceB {

    @Autowired
    @Lazy
    private ServiceA serviceA;

    public String getMessageB(){
        return "Hello from Service B";
    }

    public String getMessageFromA(){
        return serviceA.getMessageFromB();
    }
}
