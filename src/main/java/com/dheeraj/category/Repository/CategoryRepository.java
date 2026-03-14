package com.dheeraj.category.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dheeraj.category.Entity.Category;


public interface CategoryRepository extends JpaRepository<Category, Integer>{

}
