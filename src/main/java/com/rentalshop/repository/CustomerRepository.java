package com.rentalshop.repository;

import com.rentalshop.entity.Customer;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByPhone(String phone);
    boolean existsByCitizenId(String citizenId);
    Optional<Customer> findByAccountUsername(String username);
}
