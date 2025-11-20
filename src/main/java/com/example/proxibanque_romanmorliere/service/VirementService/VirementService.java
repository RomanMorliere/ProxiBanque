package com.example.proxibanque_romanmorliere.service.VirementService;

public interface VirementService {

    void virement(Long idCompteSource, Long idCompteDest, double montant);
}