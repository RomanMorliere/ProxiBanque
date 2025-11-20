package com.example.proxibanque_romanmorliere.service.VirementService;


import com.example.proxibanque_romanmorliere.entity.Compte;
import com.example.proxibanque_romanmorliere.entity.CompteCourant;
import com.example.proxibanque_romanmorliere.repository.CompteRepository;
import com.example.proxibanque_romanmorliere.service.VirementService.VirementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VirementServiceImpl implements VirementService {

    private final CompteRepository compteRepository;

    @Override
    public void virement(Long idSource, Long idDest, double montant) {

        if (montant <= 0) {
            throw new RuntimeException("Montant invalide");
        }

        Compte src = compteRepository.findById(idSource)
                .orElseThrow(() -> new RuntimeException("Compte source non trouvé"));
        Compte dst = compteRepository.findById(idDest)
                .orElseThrow(() -> new RuntimeException("Compte destination non trouvé"));

        if (src instanceof CompteCourant cc) {
            if (src.getSolde() - montant < -cc.getDecouvertAutorise()) {
                throw new RuntimeException("Découvert dépassé");
            }
        } else {
            if (src.getSolde() - montant < 0) {
                throw new RuntimeException("Compte épargne ne peut pas être débiteur");
            }
        }

        src.setSolde(src.getSolde() - montant);
        dst.setSolde(dst.getSolde() + montant);

        compteRepository.save(src);
        compteRepository.save(dst);
    }
}
