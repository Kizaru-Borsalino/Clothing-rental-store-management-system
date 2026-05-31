package com.rentalshop.service;

import com.rentalshop.dto.PromotionForm;
import com.rentalshop.entity.Promotion;
import com.rentalshop.repository.PromotionRepository;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.stereotype.Service;

@Service
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final DataSource dataSource;

    public PromotionService(PromotionRepository promotionRepository, DataSource dataSource) {
        this.promotionRepository = promotionRepository;
        this.dataSource = dataSource;
    }

    public List<Promotion> findAll() {
        return promotionRepository.findAllByOrderByIdDesc();
    }

    public List<Promotion> findActiveToday() {
        LocalDate today = LocalDate.now();
        return promotionRepository.findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqualOrderByIdDesc("ACTIVE", today, today);
    }

    public void create(PromotionForm form) {
        if (form.getStartDate() != null && form.getEndDate() != null && form.getStartDate().isAfter(form.getEndDate())) {
            throw new IllegalArgumentException("Ngày bắt đầu phải nhỏ hơn hoặc bằng ngày kết thúc");
        }
        try (Connection connection = dataSource.getConnection();
             CallableStatement cs = connection.prepareCall("{call SP_THEM_KHUYENMAI(?,?,?,?,?,?)}")) {
            cs.setString(1, form.getName());
            cs.setDate(2, java.sql.Date.valueOf(form.getStartDate()));
            cs.setDate(3, java.sql.Date.valueOf(form.getEndDate()));
            cs.setString(4, normalize(form.getPromotionType(), "PERCENT"));
            cs.setBigDecimal(5, form.getValue());
            cs.registerOutParameter(6, Types.NUMERIC);
            cs.execute();
        } catch (SQLException ex) {
            throw new IllegalStateException(resolveMessage(ex), ex);
        }
    }

    private String normalize(String value, String fallback) {
        if (value == null || value.isBlank()) {
            return fallback;
        }
        return value.trim().toUpperCase();
    }

    private String resolveMessage(SQLException ex) {
        String message = ex.getMessage();
        if (message == null || message.isBlank()) {
            return "Không thể tạo khuyến mãi";
        }
        if (message.contains("ORA-20061")) return "Tên khuyến mãi không được để trống";
        if (message.contains("ORA-20062")) return "Ngày khuyến mãi không hợp lệ";
        return message;
    }
}
