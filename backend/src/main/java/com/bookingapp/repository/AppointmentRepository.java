
package com.bookingapp.repository;

import com.bookingapp.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByProviderIdAndAppointmentDate(Long providerId, LocalDate date);
    List<Appointment> findByCustomerId(Long customerId);
}
