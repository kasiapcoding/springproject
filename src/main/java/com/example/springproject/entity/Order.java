package com.example.springproject.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name="orders", schema="springdb1")
@Data
public class Order  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long orderId;

    @Column(name="customer_name")
    private String customerName;

    @JsonManagedReference
    @OneToMany(mappedBy="order", fetch=FetchType.LAZY)
    private List<Item> items;
}
