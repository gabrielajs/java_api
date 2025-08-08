package com.example.demo.domain.repository;

import org.springframework.stereotype.Repository;
import com.example.demo.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByAccountNumber(String accountNumber);
}
