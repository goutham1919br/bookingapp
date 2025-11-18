
package com.bookingapp.controller;

import com.bookingapp.entity.Appointment;
import com.bookingapp.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @PostMapping
    public Appointment create(@RequestBody Appointment a){
        a.setStatus("BOOKED");
        return appointmentRepository.save(a);
    }

    @GetMapping("/provider/{providerId}/date/{date}")
    public List<Appointment> byProviderDate(@PathVariable Long providerId, @PathVariable String date){
        LocalDate d = LocalDate.parse(date);
        return appointmentRepository.findByProviderIdAndAppointmentDate(providerId, d);
    }

    @GetMapping("/customer/{customerId}")
    public List<Appointment> byCustomer(@PathVariable Long customerId){
        return appointmentRepository.findByCustomerId(customerId);
    }

    @PutMapping("/{id}/cancel")
    public Appointment cancel(@PathVariable Long id){
        Appointment a = appointmentRepository.findById(id).orElseThrow();
        a.setStatus("CANCELLED");
        return appointmentRepository.save(a);
    }
}
