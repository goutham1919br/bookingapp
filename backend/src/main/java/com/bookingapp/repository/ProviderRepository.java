
package com.bookingapp.repository;

import com.bookingapp.entity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProviderRepository extends JpaRepository<Provider, Long> {
    List<Provider> findByServiceId(Long serviceId);
}
