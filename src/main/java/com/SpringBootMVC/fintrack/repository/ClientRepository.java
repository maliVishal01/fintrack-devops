package com.SpringBootMVC.fintrack.repository;

import com.SpringBootMVC.fintrack.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Integer> {

}
