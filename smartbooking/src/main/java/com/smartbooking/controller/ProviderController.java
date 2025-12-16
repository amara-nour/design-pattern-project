package com.smartbooking.controller;

import com.smartbooking.domain.entities.Provider;
import com.smartbooking.repository.providerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/providers")
public class ProviderController {

    @Autowired
    private providerRepository providerRepository;

    // GET /providers → récupérer tous les providers
    @GetMapping
    public List<Provider> getAllProviders() {
        return providerRepository.findAll();
    }

    // GET /providers/{id} → récupérer un provider par ID
    @GetMapping("/{id}")
    public ResponseEntity<Provider> getProviderById(@PathVariable Long id) {
        Optional<Provider> provider = providerRepository.findById(id);
        return provider.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /providers → créer un nouveau provider
    @PostMapping
    public Provider createProvider(@RequestBody Provider provider) {
        return providerRepository.save(provider);
    }

    // PUT /providers/{id} → mettre à jour un provider existant
    @PutMapping("/{id}")
    public ResponseEntity<Provider> updateProvider(@PathVariable Long id, @RequestBody Provider providerDetails) {
        Optional<Provider> optionalProvider = providerRepository.findById(id);
        if (optionalProvider.isPresent()) {
            Provider provider = optionalProvider.get();
            provider.setName(providerDetails.getName());
            provider.setEmail(providerDetails.getEmail());
            provider.setSpeciality(providerDetails.getSpeciality());
            Provider updatedProvider = providerRepository.save(provider);
            return ResponseEntity.ok(updatedProvider);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /providers/{id} → supprimer un provider
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProvider(@PathVariable Long id) {
        if (providerRepository.existsById(id)) {
            providerRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
