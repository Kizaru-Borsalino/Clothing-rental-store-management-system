package com.rentalshop.repository;

import com.rentalshop.entity.Category;
import com.rentalshop.entity.RecordStatus;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByStatusOrderByNameAsc(RecordStatus status);

    @Query("select max(c.updatedAt) from Category c")
    LocalDateTime findLatestUpdatedAt();
}

