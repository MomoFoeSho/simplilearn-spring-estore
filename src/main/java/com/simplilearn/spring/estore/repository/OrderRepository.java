package com.simplilearn.spring.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.simplilearn.spring.estore.models.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Integer> {

}