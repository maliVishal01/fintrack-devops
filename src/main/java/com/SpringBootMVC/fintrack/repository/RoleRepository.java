package com.SpringBootMVC.fintrack.repository;

import com.SpringBootMVC.fintrack.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Role findByName(String role);
}
