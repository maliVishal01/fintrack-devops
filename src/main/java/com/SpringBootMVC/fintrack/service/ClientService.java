package com.SpringBootMVC.fintrack.service;

import com.SpringBootMVC.fintrack.entity.Client;

public interface ClientService {
    void saveClient(Client client);
    Client findClientById(int id);
}
