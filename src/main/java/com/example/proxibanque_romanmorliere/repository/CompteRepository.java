package com.example.proxibanque_romanmorliere.repository;

import com.example.proxibanque_romanmorliere.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}
