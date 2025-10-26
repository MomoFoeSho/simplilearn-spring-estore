package com.simplilearn.spring.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.simplilearn.spring.estore.models.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {

}