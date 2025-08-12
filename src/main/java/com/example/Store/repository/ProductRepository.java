package com.example.Store.repository;

import com.example.Store.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public  interface ProductRepository extends JpaRepository <Product,Long> {

    List<Product> findByName(String product);
}
