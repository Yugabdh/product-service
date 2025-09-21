package com.example.inventory_service.entity;

import jakarta.persistence.*;
import org.antlr.v4.runtime.misc.NotNull;

@Entity
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long id;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "id")
    private Product product;

    @NotNull
    private Integer quantityInStock; // The current stock level of the product

    private Integer quantityOnOrder; // Optional field, if you are tracking order levels

    private Integer quantityReserved; // Optional, if you're tracking items reserved (e.g., in shopping carts)

}
