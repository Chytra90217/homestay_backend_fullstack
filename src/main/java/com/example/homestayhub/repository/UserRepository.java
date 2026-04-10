package com.example.homestayhub.repository;

import com.example.homestayhub.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    Optional<User> findFirstByEmailAndPasswordOrderByIdAsc(String email, String password);
}
