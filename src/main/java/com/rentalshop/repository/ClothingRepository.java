package com.rentalshop.repository;

import com.rentalshop.entity.Clothing;
import com.rentalshop.entity.RecordStatus;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClothingRepository extends JpaRepository<Clothing, Long> {
    List<Clothing> findByStatusOrderByIdDesc(RecordStatus status);
    List<Clothing> findByStatusAndCategory_IdOrderByIdDesc(RecordStatus status, Long categoryId);
    List<Clothing> findByCategory_IdOrderByIdDesc(Long categoryId);
    List<Clothing> findAllByOrderByIdDesc();

    @Query("select max(c.updatedAt) from Clothing c")
    LocalDateTime findLatestUpdatedAt();
}

