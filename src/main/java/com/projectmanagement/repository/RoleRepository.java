package com.projectmanagement.repository;

import com.projectmanagement.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByName(String name);                 // exact
    Optional<Role> findByNameIgnoreCase(String name);       // case-insensitive (optional)
}
