package com.example.proxibanque_romanmorliere.service.CompteService;

import com.example.proxibanque_romanmorliere.entity.CompteCourant;
import com.example.proxibanque_romanmorliere.entity.CompteEpargne;

public interface CompteService {

    CompteCourant createCompteCourant(Long clientId);

    CompteEpargne createCompteEpargne(Long clientId);
}
