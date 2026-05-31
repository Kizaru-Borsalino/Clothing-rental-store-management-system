package com.rentalshop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class BookingDetailId implements Serializable {

    @Column(name = "MABOOKING")
    private Long bookingId;

    @Column(name = "MAQA")
    private Long clothingId;

    public BookingDetailId() {
    }

    public BookingDetailId(Long bookingId, Long clothingId) {
        this.bookingId = bookingId;
        this.clothingId = clothingId;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Long getClothingId() {
        return clothingId;
    }

    public void setClothingId(Long clothingId) {
        this.clothingId = clothingId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookingDetailId that)) return false;
        return Objects.equals(bookingId, that.bookingId) && Objects.equals(clothingId, that.clothingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId, clothingId);
    }
}
