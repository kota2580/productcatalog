package com.example.dao;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.ProductEntity;

public interface ProductDAO extends JpaRepository<ProductEntity,Integer>{

}
