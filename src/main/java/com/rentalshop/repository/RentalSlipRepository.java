package com.rentalshop.repository;

import com.rentalshop.entity.RentalSlip;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RentalSlipRepository extends JpaRepository<RentalSlip, Long> {

    @EntityGraph(attributePaths = {"customer", "employee", "promotion", "details", "details.clothing"})
    List<RentalSlip> findAllByOrderByIdDesc();

    @EntityGraph(attributePaths = {"customer", "employee", "promotion", "details", "details.clothing"})
    @Query("select r from RentalSlip r where r.id = :id")
    Optional<RentalSlip> findWithDetailsById(@Param("id") Long id);
}
