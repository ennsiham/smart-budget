package com.project.smartbudget.repository;

import com.project.smartbudget.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    //UserDetails findByEmail(String email);
}
