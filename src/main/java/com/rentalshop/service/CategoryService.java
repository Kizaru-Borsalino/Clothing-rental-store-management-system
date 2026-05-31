package com.rentalshop.service;

import com.rentalshop.dto.CategoryForm;
import com.rentalshop.entity.Category;
import com.rentalshop.entity.RecordStatus;
import com.rentalshop.repository.CategoryRepository;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final DataSource dataSource;

    public CategoryService(CategoryRepository categoryRepository, DataSource dataSource) {
        this.categoryRepository = categoryRepository;
        this.dataSource = dataSource;
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public List<Category> findActive() {
        return categoryRepository.findByStatusOrderByNameAsc(RecordStatus.ACTIVE);
    }

    public LocalDateTime findLatestUpdatedAt() {
        return categoryRepository.findLatestUpdatedAt();
    }

    public Category getById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy loại quần áo"));
    }

    public void save(CategoryForm form) {
        if (form.getId() == null) {
            callCreateProcedure(form);
            return;
        }
        callUpdateProcedure(form);
    }

    public void softDelete(Long id) {
        try (Connection connection = dataSource.getConnection();
             CallableStatement cs = connection.prepareCall("{call SP_XOA_MEM_LOAIQUANAO(?)}")) {
            cs.setLong(1, id);
            cs.execute();
        } catch (SQLException ex) {
            throw new IllegalStateException(resolveOracleMessage(ex, "Không thể xóa mềm loại quần áo"), ex);
        }
    }

    private void callCreateProcedure(CategoryForm form) {
        try (Connection connection = dataSource.getConnection();
             CallableStatement cs = connection.prepareCall("{call SP_THEM_LOAIQUANAO(?,?,?)}")) {
            cs.setString(1, form.getName());
            cs.setString(2, form.getDescription());
            cs.setString(3, normalizeStatus(form.getStatus()));
            cs.execute();
        } catch (SQLException ex) {
            throw new IllegalStateException(resolveOracleMessage(ex, "Không thể thêm loại quần áo"), ex);
        }
    }

    private void callUpdateProcedure(CategoryForm form) {
        try (Connection connection = dataSource.getConnection();
             CallableStatement cs = connection.prepareCall("{call SP_SUA_LOAIQUANAO(?,?,?,?,?)}")) {
            cs.setLong(1, form.getId());
            cs.setString(2, form.getName());
            cs.setString(3, form.getDescription());
            cs.setString(4, normalizeStatus(form.getStatus()));
            if (form.getVersionNo() == null) {
                cs.setNull(5, java.sql.Types.NUMERIC);
            } else {
                cs.setLong(5, form.getVersionNo());
            }
            cs.execute();
        } catch (SQLException ex) {
            throw new IllegalStateException(resolveOracleMessage(ex, "Không thể cập nhật loại quần áo"), ex);
        }
    }

    private String normalizeStatus(String status) {
        if (status == null || status.isBlank()) {
            return RecordStatus.ACTIVE.name();
        }
        return status.trim().toUpperCase();
    }

    private String resolveOracleMessage(SQLException ex, String fallback) {
        String message = ex.getMessage();
        if (message == null || message.isBlank()) {
            return fallback;
        }
        if (message.contains("ORA-20021")) return "Tên loại quần áo không được để trống";
        if (message.contains("ORA-20022")) return "Tên loại quần áo đã tồn tại";
        if (message.contains("ORA-20024")) return "Không tìm thấy loại quần áo cần sửa";
        if (message.contains("ORA-20025")) return "Tên loại quần áo đã tồn tại";
        if (message.contains("ORA-20026")) return "Không tìm thấy loại quần áo cần xóa";
        if (message.contains("ORA-20031")) return "Dữ liệu loại quần áo vừa được người khác cập nhật. Vui lòng tải lại trang rồi thao tác lại";
        if (message.contains("ORA-20032")) return "Không tìm thấy loại quần áo cần thao tác";
        if (message.contains("ORA-00054")) return "Bản ghi đang bị khóa bởi giao dịch khác. Vui lòng thử lại";
        return message;
    }
}
