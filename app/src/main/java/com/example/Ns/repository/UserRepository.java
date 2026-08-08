package com.example.Ns.repository;

import com.example.Ns.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUserId(String userId);

    Optional<User> findByMobileNumber(String mobileNumber);

    Optional<User> findByEmail(String email);

    boolean existsByUserId(String userId);

    boolean existsByMobileNumber(String mobileNumber);

    boolean existsByEmail(String email);

    List<User> findAllByRole(com.example.Ns.enums.Role role);

}