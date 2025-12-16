package com.smartbooking.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.smartbooking.domain.entities.ServiceEntity;
import com.smartbooking.repository.ServiceRepository;

@RestController
@RequestMapping("/services")
public class ServiceController {

    private final ServiceRepository serviceRepository;

    public ServiceController(ServiceRepository serviceRepository) { this.serviceRepository = serviceRepository; }

    @PostMapping
    public ServiceEntity createService(@RequestBody ServiceEntity service) { return serviceRepository.save(service); }

    @GetMapping
    public List<ServiceEntity> getAllServices() { return serviceRepository.findAll(); }

    @GetMapping("/{id}")
    public ServiceEntity getService(@PathVariable Long id) { return serviceRepository.findById(id).orElse(null); }

    @PutMapping("/{id}")
    public ServiceEntity updateService(@PathVariable Long id, @RequestBody ServiceEntity updatedService) {
        return serviceRepository.findById(id)
                .map(service -> {
                    service.setName(updatedService.getName());
                    service.setPrice(updatedService.getPrice());
                    service.setDuration(updatedService.getDuration());
                    return serviceRepository.save(service);
                }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteService(@PathVariable Long id) {
        serviceRepository.deleteById(id);
        return "Service supprimé";
    }
}
