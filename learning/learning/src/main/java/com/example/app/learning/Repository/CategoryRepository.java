package com.example.app.learning.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.app.learning.Entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    public List<Category> findAll();
}