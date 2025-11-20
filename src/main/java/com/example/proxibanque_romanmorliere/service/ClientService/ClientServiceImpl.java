package com.example.proxibanque_romanmorliere.service.ClientService;


import com.example.proxibanque_romanmorliere.entity.Client;
import com.example.proxibanque_romanmorliere.repository.ClientRepository;
import com.example.proxibanque_romanmorliere.service.ClientService.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    @Override
    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client updateClient(Long id, Client client) {
        Client existing = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));

        existing.setNom(client.getNom());
        existing.setPrenom(client.getPrenom());
        existing.setAdresse(client.getAdresse());
        existing.setCodePostal(client.getCodePostal());
        existing.setVille(client.getVille());
        existing.setTelephone(client.getTelephone());

        return clientRepository.save(existing);
    }

    @Override
    public Client getClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));
    }

    @Override
    public void deleteClient(Long id) {
        Client client = getClient(id);
        clientRepository.delete(client);
    }

    @Override
    public List<Client> getClientsFortunes() {
        return clientRepository.findAll().stream()
                .filter(c -> c.getTotalSolde() > 500_000)
                .toList();
    }
}
