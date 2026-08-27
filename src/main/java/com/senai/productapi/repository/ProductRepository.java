package com.senai.productapi.repository;

import com.senai.productapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // selecionar os produtos por categoria
    @Query("SELECT p FROM product p WHERE p.category.id = :categoryId")
    List<Product> getProductByCategory(@Param("categoryId") Long categoryId);

    // selecionar um produto pelo seu identificador
    Product findByProductIdentifier(String productIdentifier);
}
