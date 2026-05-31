package com.rentalshop.repository;

import com.rentalshop.entity.Promotion;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {
    List<Promotion> findAllByOrderByIdDesc();
    List<Promotion> findByStatusOrderByIdDesc(String status);
    List<Promotion> findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqualOrderByIdDesc(String status, LocalDate date1, LocalDate date2);
}
