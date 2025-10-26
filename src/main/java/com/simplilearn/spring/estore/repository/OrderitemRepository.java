package com.simplilearn.spring.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.simplilearn.spring.estore.models.Orderitem;

@Repository
public interface OrderitemRepository extends JpaRepository<Orderitem,Integer> {

}