package com.example.proxibanque_romanmorliere.repository;

import com.example.proxibanque_romanmorliere.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
