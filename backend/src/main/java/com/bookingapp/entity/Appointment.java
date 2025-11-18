
package com.bookingapp.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointments")
public class Appointment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long customerId;
    private Long providerId;
    private Long serviceId;
    private LocalDate appointmentDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String status; // BOOKED, CANCELLED, COMPLETED

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Long getCustomerId(){return customerId;}
    public void setCustomerId(Long customerId){this.customerId=customerId;}
    public Long getProviderId(){return providerId;}
    public void setProviderId(Long providerId){this.providerId=providerId;}
    public Long getServiceId(){return serviceId;}
    public void setServiceId(Long serviceId){this.serviceId=serviceId;}
    public LocalDate getAppointmentDate(){return appointmentDate;}
    public void setAppointmentDate(LocalDate appointmentDate){this.appointmentDate=appointmentDate;}
    public LocalTime getStartTime(){return startTime;}
    public void setStartTime(LocalTime startTime){this.startTime=startTime;}
    public LocalTime getEndTime(){return endTime;}
    public void setEndTime(LocalTime endTime){this.endTime=endTime;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
}
