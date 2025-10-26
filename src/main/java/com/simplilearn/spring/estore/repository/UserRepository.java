package com.simplilearn.spring.estore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.simplilearn.spring.estore.models.User;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    public List<User> findByEmailAndPassword(String email, String password);
}