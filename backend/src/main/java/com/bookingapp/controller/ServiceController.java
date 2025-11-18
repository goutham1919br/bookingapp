
package com.bookingapp.controller;

import com.bookingapp.entity.ServiceEntity;
import com.bookingapp.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceController {
    @Autowired
    private ServiceRepository serviceRepository;

    @GetMapping
    public List<ServiceEntity> list(){ return serviceRepository.findAll(); }

    @PostMapping
    public ServiceEntity create(@RequestBody ServiceEntity s){ return serviceRepository.save(s); }

    @PutMapping("/{id}")
    public ServiceEntity update(@PathVariable Long id, @RequestBody ServiceEntity s){
        s.setId(id); return serviceRepository.save(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){ serviceRepository.deleteById(id); }
}
