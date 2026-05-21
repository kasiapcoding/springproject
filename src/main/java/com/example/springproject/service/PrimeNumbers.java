package com.example.springproject.service;

import org.springframework.stereotype.Service;


//This is to create a test class using Junit and Mockito if needed
public class PrimeNumbers {

    public boolean checkPrime(int v) {
        if (v <= 1) return false;
        if (v == 2) return true;

        for (int i = 2; i <= Math.sqrt(v); i++) {
            if (v % i == 0) {
                return false;
            }
        }
        return true;
    }
}
