package com.example.springproject.repository;

import com.example.springproject.entity.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // N+1 problem - default findAll() cause N+1
    // Just using findAll() inherited from JpaRepository triggers it
    @Query("SELECT o FROM Order o")
    List<Order> findAllNPlusOne();

    //Fix 1: EntityGraph(No custom SQL)
    @EntityGraph(attributePaths = {"items"})
    List<Order> findAll();

    //Fix 2: Custom JOIN FETCH Query
    @Query("SELECT o FROM Order o JOIN FETCH o.items")
    List<Order> findAllWithJoinFetch();

}