package com.mibancavirtual.persistence.repository;

import com.mibancavirtual.persistence.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @EntityGraph(attributePaths = "customer")
    Optional<User> findByUsername(String username);
}
