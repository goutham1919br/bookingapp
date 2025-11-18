
package com.bookingapp.config;

import com.bookingapp.entity.ServiceEntity;
import com.bookingapp.entity.User;
import com.bookingapp.entity.Provider;
import com.bookingapp.repository.ServiceRepository;
import com.bookingapp.repository.UserRepository;
import com.bookingapp.repository.ProviderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInit {

    @Bean
    CommandLineRunner init(ServiceRepository serviceRepository, UserRepository userRepository, ProviderRepository providerRepository){
        return args -> {
            ServiceEntity s1 = new ServiceEntity();
            s1.setName("General Consultation");
            s1.setDescription("30 minute consultation");
            s1.setDurationMinutes(30);
            serviceRepository.save(s1);

            User admin = new User();
            admin.setName("Admin");
            admin.setEmail("admin@local");
            admin.setPassword("admin");
            admin.setRole("ADMIN");
            userRepository.save(admin);

            User provUser = new User();
            provUser.setName("Dr. Alice");
            provUser.setEmail("alice@local");
            provUser.setPassword("password");
            provUser.setRole("PROVIDER");
            userRepository.save(provUser);

            Provider p = new Provider();
            p.setUserId(provUser.getId());
            p.setServiceId(s1.getId());
            p.setBio("Experienced consultant");
            providerRepository.save(p);
        };
    }
}
