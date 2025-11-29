package com.ma.tp18.client.controller;

import com.ma.tp18.client.entities.Client;
import com.ma.tp18.client.repository.ClientRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
public class ClientController {

    @Autowired
    ClientRepository clientRepository;

    @GetMapping("/clients")
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    // CORRECTION APPORTÉE ICI: Changement de /client/{id} à /clients/{id}
    // L'URL Feign correspond maintenant à cette méthode.
    @GetMapping("/clients/{id}")
    public Client findById(@PathVariable Long id) throws Exception {
        return clientRepository.findById(id)
                .orElseThrow(() -> new Exception("Client non trouvé, ID : " + id));
    }
}