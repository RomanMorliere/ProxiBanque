package com.example.proxibanque_romanmorliere.service.CompteService;


import com.example.proxibanque_romanmorliere.entity.*;
import com.example.proxibanque_romanmorliere.repository.ClientRepository;
import com.example.proxibanque_romanmorliere.repository.CompteRepository;
import com.example.proxibanque_romanmorliere.service.CompteService.CompteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompteServiceImpl implements CompteService {

    private final ClientRepository clientRepository;
    private final CompteRepository compteRepository;

    @Override
    public CompteCourant createCompteCourant(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));

        CompteCourant compte = new CompteCourant();
        compte.setNumeroCompte("CC" + clientId);
        compte.setSolde(0);

        compteRepository.save(compte);

        client.setCompteCourant(compte);
        clientRepository.save(client);

        return compte;
    }

    @Override
    public CompteEpargne createCompteEpargne(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));

        CompteEpargne compte = new CompteEpargne();
        compte.setNumeroCompte("CE" + clientId);
        compte.setSolde(0);

        compteRepository.save(compte);

        client.setCompteEpargne(compte);
        clientRepository.save(client);

        return compte;
    }
}
