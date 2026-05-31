package com.rentalshop.service;

import com.rentalshop.dto.RentalSlipCreateForm;
import com.rentalshop.entity.Booking;
import com.rentalshop.entity.Employee;
import com.rentalshop.entity.RentalSlip;
import com.rentalshop.repository.EmployeeRepository;
import com.rentalshop.repository.RentalSlipRepository;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.stereotype.Service;

@Service
public class RentalSlipService {

    private final BookingService bookingService;
    private final EmployeeRepository employeeRepository;
    private final RentalSlipRepository rentalSlipRepository;
    private final DataSource dataSource;

    public RentalSlipService(BookingService bookingService,
                             EmployeeRepository employeeRepository,
                             RentalSlipRepository rentalSlipRepository,
                             DataSource dataSource) {
        this.bookingService = bookingService;
        this.employeeRepository = employeeRepository;
        this.rentalSlipRepository = rentalSlipRepository;
        this.dataSource = dataSource;
    }

    public List<Booking> findPendingBookings() {
        return bookingService.findPendingBookings();
    }

    public Booking getBookingForCreate(Long bookingId) {
        return bookingService.getDetailedById(bookingId);
    }

    public void createFromBooking(String username, RentalSlipCreateForm form) {
        Employee employee = employeeRepository.findByAccountUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy nhân viên đang đăng nhập"));

        try (Connection connection = dataSource.getConnection();
             CallableStatement cs = connection.prepareCall("{call SP_TAO_PHIEUTHUE_TU_BOOKING(?,?,?,?,?,?)}")) {
            cs.setLong(1, form.getBookingId());
            cs.setLong(2, employee.getId());
            cs.setString(3, normalize(form.getRentalMethod(), "TRUC_TIEP"));
            cs.setString(4, normalize(form.getStatus(), "DANG_THUE"));
            if (form.getPromotionId() == null) {
                cs.setNull(5, Types.NUMERIC);
            } else {
                cs.setLong(5, form.getPromotionId());
            }
            cs.registerOutParameter(6, Types.NUMERIC);
            cs.execute();
        } catch (SQLException ex) {
            throw new IllegalStateException(resolveMessage(ex), ex);
        }
    }

    public List<RentalSlip> findAll() {
        return rentalSlipRepository.findAllByOrderByIdDesc();
    }

    public RentalSlip getById(Long id) {
        return rentalSlipRepository.findWithDetailsById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy phiếu thuê"));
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
            return "Không thể tạo phiếu thuê";
        }
        if (message.contains("ORA-20071")) return "Booking không tồn tại";
        if (message.contains("ORA-20072")) return "Chỉ tạo phiếu thuê từ booking đang chờ xác nhận";
        if (message.contains("ORA-20073")) return "Khuyến mãi không hợp lệ hoặc đã hết hạn";
        if (message.contains("ORA-20074")) return "Số lượng tồn kho không đủ để tạo phiếu thuê";
        return message;
    }
}
