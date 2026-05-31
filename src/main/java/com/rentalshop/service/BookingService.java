package com.rentalshop.service;

import com.rentalshop.dto.BookingCreateRequest;
import com.rentalshop.dto.BookingItemRequest;
import com.rentalshop.entity.*;
import com.rentalshop.repository.BookingRepository;
import com.rentalshop.repository.ClothingRepository;
import com.rentalshop.repository.CustomerRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

    private final ClothingRepository clothingRepository;
    private final CustomerRepository customerRepository;
    private final BookingRepository bookingRepository;

    public BookingService(ClothingRepository clothingRepository,
                          CustomerRepository customerRepository,
                          BookingRepository bookingRepository) {
        this.clothingRepository = clothingRepository;
        this.customerRepository = customerRepository;
        this.bookingRepository = bookingRepository;
    }

    public BookingCreateRequest buildDefaultRequest() {
        BookingCreateRequest request = new BookingCreateRequest();
        List<BookingItemRequest> items = new ArrayList<>();
        for (Clothing clothing : clothingRepository.findByStatusOrderByIdDesc(RecordStatus.ACTIVE)) {
            BookingItemRequest item = new BookingItemRequest();
            item.setClothingId(clothing.getId());
            item.setClothingName(clothing.getName() + " - size " + clothing.getSize() + " - màu " + clothing.getColor());
            item.setAvailableQuantity(clothing.getTotalQuantity());
            item.setQuantity(0);
            items.add(item);
        }
        request.setItems(items);
        return request;
    }

    @Transactional
    public void createBooking(String username, BookingCreateRequest request) {
        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new IllegalArgumentException("Ngày bắt đầu phải nhỏ hơn hoặc bằng ngày kết thúc");
        }

        Customer customer = customerRepository.findByAccountUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy thông tin khách hàng"));

        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setBookingDate(LocalDateTime.now());
        booking.setStartDate(request.getStartDate());
        booking.setEndDate(request.getEndDate());
        booking.setDeposit(request.getDeposit() == null ? BigDecimal.ZERO : request.getDeposit());
        booking.setStatus(BookingStatus.PENDING);
        booking.setNote(request.getNote());

        boolean hasItem = false;
        for (BookingItemRequest item : request.getItems()) {
            Integer quantity = item.getQuantity() == null ? 0 : item.getQuantity();
            if (quantity <= 0) {
                continue;
            }
            Clothing clothing = clothingRepository.findById(item.getClothingId())
                    .orElseThrow(() -> new IllegalArgumentException("Quần áo không tồn tại"));
            if (quantity > clothing.getTotalQuantity()) {
                throw new IllegalArgumentException("Số lượng đặt vượt quá tồn kho của " + clothing.getName());
            }

            BookingDetail detail = new BookingDetail();
            detail.setClothing(clothing);
            detail.setQuantity(quantity);
            booking.addDetail(detail);
            hasItem = true;
        }

        if (!hasItem) {
            throw new IllegalArgumentException("Bạn phải chọn ít nhất 1 sản phẩm để đặt");
        }

        bookingRepository.save(booking);
    }

    public List<Booking> findCustomerBookings(String username) {
        Customer customer = customerRepository.findByAccountUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy thông tin khách hàng"));
        return bookingRepository.findByCustomerOrderByIdDesc(customer);
    }

    public List<Booking> findPendingBookings() {
        return bookingRepository.findByStatusOrderByIdDesc(BookingStatus.PENDING);
    }

    public Booking getDetailedById(Long id) {
        return bookingRepository.findDetailedById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy booking"));
    }
}
