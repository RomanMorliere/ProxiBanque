package com.example.proxibanque_romanmorliere.controller;


import com.example.proxibanque_romanmorliere.entity.CompteCourant;
import com.example.proxibanque_romanmorliere.entity.CompteEpargne;
import com.example.proxibanque_romanmorliere.entity.Client;
import com.example.proxibanque_romanmorliere.service.ClientService.ClientService;
import com.example.proxibanque_romanmorliere.service.CompteService.CompteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comptes")
@RequiredArgsConstructor
public class CompteController {

    private final CompteService compteService;
    private final ClientService clientService;

    @PostMapping("/courant/{clientId}")
    public CompteCourant createCompteCourant(@PathVariable Long clientId) {
        return compteService.createCompteCourant(clientId);
    }

    @PostMapping("/epargne/{clientId}")
    public CompteEpargne createCompteEpargne(@PathVariable Long clientId) {
        return compteService.createCompteEpargne(clientId);
    }

    @GetMapping("/client/{clientId}")
    public Client getComptesClient(@PathVariable Long clientId) {
        return clientService.getClient(clientId);
    }
}
