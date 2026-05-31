package com.rentalshop.service;

import com.rentalshop.dto.ClothingForm;
import com.rentalshop.entity.Clothing;
import com.rentalshop.entity.RecordStatus;
import com.rentalshop.repository.ClothingRepository;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ClothingService {

    private final ClothingRepository clothingRepository;
    private final CategoryService categoryService;
    private final FileStorageService fileStorageService;
    private final DataSource dataSource;

    public ClothingService(ClothingRepository clothingRepository,
                           CategoryService categoryService,
                           FileStorageService fileStorageService,
                           DataSource dataSource) {
        this.clothingRepository = clothingRepository;
        this.categoryService = categoryService;
        this.fileStorageService = fileStorageService;
        this.dataSource = dataSource;
    }

    public List<Clothing> findAll() {
        return clothingRepository.findAllByOrderByIdDesc();
    }

    public List<Clothing> findAllByCategory(Long categoryId) {
        if (categoryId == null) {
            return findAll();
        }
        return clothingRepository.findByCategory_IdOrderByIdDesc(categoryId);
    }

    public List<Clothing> findActive() {
        return clothingRepository.findByStatusOrderByIdDesc(RecordStatus.ACTIVE);
    }

    public List<Clothing> findActiveByCategory(Long categoryId) {
        if (categoryId == null) {
            return findActive();
        }
        return clothingRepository.findByStatusAndCategory_IdOrderByIdDesc(RecordStatus.ACTIVE, categoryId);
    }

    public LocalDateTime findLatestUpdatedAt() {
        return clothingRepository.findLatestUpdatedAt();
    }

    public long countAll() {
        return clothingRepository.count();
    }

    public Clothing getById(Long id) {
        return clothingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy quần áo"));
    }

    public void save(ClothingForm form, MultipartFile imageFile) {
        String imagePath = resolveImagePath(form, imageFile);
        if (form.getId() == null) {
            callCreateProcedure(form, imagePath);
            return;
        }
        callUpdateProcedure(form, imagePath);
    }

    public void softDelete(Long id) {
        try (Connection connection = dataSource.getConnection();
             CallableStatement cs = connection.prepareCall("{call sp_xoa_mem_quanao(?)}")) {
            cs.setLong(1, id);
            cs.execute();
        } catch (SQLException ex) {
            throw new IllegalStateException(resolveOracleMessage(ex, "Không thể xóa mềm quần áo"), ex);
        }
    }

    private void callCreateProcedure(ClothingForm form, String imagePath) {
        try (Connection connection = dataSource.getConnection();
             CallableStatement cs = connection.prepareCall("{call sp_them_quanao(?,?,?,?,?,?,?,?,?,?,?)}")) {
            cs.setLong(1, form.getCategoryId());
            cs.setString(2, form.getName());
            cs.setString(3, form.getSize());
            cs.setString(4, form.getColor());
            setNullableNumber(cs, 5, form.getRentalPrice());
            setNullableNumber(cs, 6, form.getOriginalValue());
            setNullableNumber(cs, 7, form.getCompensationValue());
            setNullableInteger(cs, 8, form.getTotalQuantity());
            cs.setString(9, form.getCondition());
            cs.setString(10, imagePath);
            cs.registerOutParameter(11, Types.NUMERIC);
            cs.execute();
        } catch (SQLException ex) {
            throw new IllegalStateException(resolveOracleMessage(ex, "Không thể thêm quần áo"), ex);
        }
    }

    private void callUpdateProcedure(ClothingForm form, String imagePath) {
        try (Connection connection = dataSource.getConnection();
             CallableStatement cs = connection.prepareCall("{call sp_sua_quanao(?,?,?,?,?,?,?,?,?,?,?,?,?)}")) {
            cs.setLong(1, form.getId());
            cs.setLong(2, form.getCategoryId());
            cs.setString(3, form.getName());
            cs.setString(4, form.getSize());
            cs.setString(5, form.getColor());
            setNullableNumber(cs, 6, form.getRentalPrice());
            setNullableNumber(cs, 7, form.getOriginalValue());
            setNullableNumber(cs, 8, form.getCompensationValue());
            setNullableInteger(cs, 9, form.getTotalQuantity());
            cs.setString(10, form.getCondition());
            cs.setString(11, imagePath);
            cs.setString(12, normalizeStatus(form.getStatus()));
            setNullableLong(cs, 13, form.getVersionNo());
            cs.execute();
        } catch (SQLException ex) {
            throw new IllegalStateException(resolveOracleMessage(ex, "Không thể cập nhật quần áo"), ex);
        }
    }

    private String resolveImagePath(ClothingForm form, MultipartFile imageFile) {
        if (imageFile != null && !imageFile.isEmpty()) {
            return fileStorageService.storeClothingImage(imageFile);
        }
        if (form.getId() != null) {
            return form.getImagePath();
        }
        return null;
    }

    private String normalizeStatus(String status) {
        if (status == null || status.isBlank()) {
            return RecordStatus.ACTIVE.name();
        }
        return status.trim().toUpperCase();
    }

    private void setNullableNumber(CallableStatement cs, int index, java.math.BigDecimal value) throws SQLException {
        if (value == null) {
            cs.setNull(index, Types.NUMERIC);
            return;
        }
        cs.setBigDecimal(index, value);
    }

    private void setNullableInteger(CallableStatement cs, int index, Integer value) throws SQLException {
        if (value == null) {
            cs.setNull(index, Types.NUMERIC);
            return;
        }
        cs.setInt(index, value);
    }

    private void setNullableLong(CallableStatement cs, int index, Long value) throws SQLException {
        if (value == null) {
            cs.setNull(index, Types.NUMERIC);
            return;
        }
        cs.setLong(index, value);
    }

    private String resolveOracleMessage(SQLException ex, String fallback) {
        String message = ex.getMessage();
        if (message == null || message.isBlank()) {
            return fallback;
        }
        if (message.contains("ORA-20041")) return "Dữ liệu quần áo vừa được người khác cập nhật. Vui lòng tải lại trang rồi thao tác lại";
        if (message.contains("ORA-20042")) return "Không tìm thấy quần áo cần thao tác";
        if (message.contains("ORA-00054")) return "Bản ghi đang bị khóa bởi giao dịch khác. Vui lòng thử lại";
        if (message.contains("ORA-01403")) return "Không tìm thấy quần áo cần thao tác";
        if (message.contains("ORA-02291")) return "Loại quần áo không tồn tại";
        if (message.contains("ORA-00001")) return "Dữ liệu quần áo bị trùng khóa hoặc ràng buộc duy nhất";
        if (message.contains("ORA-00904") && message.toUpperCase().contains("HINHANH")) {
            return "Bảng QUANAO của bạn chưa có cột HINHANH. Hãy chạy schema mới trước khi khởi động web";
        }
        return message;
    }
}
