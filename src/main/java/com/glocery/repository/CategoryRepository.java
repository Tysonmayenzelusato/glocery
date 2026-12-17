package com.glocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.glocery.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}