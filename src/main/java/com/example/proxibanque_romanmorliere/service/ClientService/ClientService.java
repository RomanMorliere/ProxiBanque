package com.example.proxibanque_romanmorliere.service.ClientService;

import com.example.proxibanque_romanmorliere.entity.Client;
import java.util.List;

public interface ClientService {

    Client createClient(Client client);

    Client updateClient(Long id, Client client);

    Client getClient(Long id);

    void deleteClient(Long id);

    List<Client> getClientsFortunes();
}
