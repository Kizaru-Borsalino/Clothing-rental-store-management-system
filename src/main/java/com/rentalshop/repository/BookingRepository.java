package com.rentalshop.repository;

import com.rentalshop.entity.Booking;
import com.rentalshop.entity.BookingStatus;
import com.rentalshop.entity.Customer;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @EntityGraph(attributePaths = {"details", "details.clothing"})
    List<Booking> findByCustomerOrderByIdDesc(Customer customer);

    @EntityGraph(attributePaths = {"customer", "details", "details.clothing"})
    List<Booking> findByStatusOrderByIdDesc(BookingStatus status);

    @EntityGraph(attributePaths = {"customer", "details", "details.clothing"})
    @Query("select b from Booking b where b.id = :id")
    Optional<Booking> findDetailedById(@Param("id") Long id);
}
