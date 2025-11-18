
package com.bookingapp.controller;

import com.bookingapp.entity.Provider;
import com.bookingapp.repository.ProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/providers")
public class ProviderController {
    @Autowired
    private ProviderRepository providerRepository;

    @GetMapping
    public List<Provider> list(){ return providerRepository.findAll(); }

    @GetMapping("/service/{serviceId}")
    public List<Provider> byService(@PathVariable Long serviceId){
        return providerRepository.findByServiceId(serviceId);
    }

    @PostMapping
    public Provider create(@RequestBody Provider p){ return providerRepository.save(p); }
}
