package com.smartbooking.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.smartbooking.domain.entities.Client;
import com.smartbooking.repository.ClientRepository;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientRepository clientRepository;

    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @PostMapping
    public Client createClient(@RequestBody Client client) { return clientRepository.save(client); }

    @GetMapping
    public List<Client> getAllClients() { return clientRepository.findAll(); }

    @GetMapping("/{id}")
    public Client getClient(@PathVariable Long id) { return clientRepository.findById(id).orElse(null); }

    @PutMapping("/{id}")
    public Client updateClient(@PathVariable Long id, @RequestBody Client updatedClient) {
        return clientRepository.findById(id)
                .map(client -> {
                    client.setName(updatedClient.getName());
                    client.setEmail(updatedClient.getEmail());
                    return clientRepository.save(client);
                }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteClient(@PathVariable Long id) {
        clientRepository.deleteById(id);
        return "Client supprimé";
    }
}
