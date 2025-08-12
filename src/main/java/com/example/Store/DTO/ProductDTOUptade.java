package com.example.Store.DTO;


import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;


@AllArgsConstructor
@Data
public class ProductDTOUptade {
    private Long Id;
    private String name;
    private int price;
}
