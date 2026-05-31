package com.rentalshop.repository;

import com.rentalshop.entity.Invoice;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    boolean existsByRentalSlip_Id(Long rentalSlipId);

    @EntityGraph(attributePaths = {"rentalSlip", "rentalSlip.customer"})
    List<Invoice> findAllByOrderByIdDesc();

    @EntityGraph(attributePaths = {"rentalSlip", "rentalSlip.customer"})
    List<Invoice> findByCreatedAtBetweenOrderByIdDesc(LocalDateTime start, LocalDateTime end);

    Optional<Invoice> findByRentalSlip_Id(Long rentalSlipId);
}
