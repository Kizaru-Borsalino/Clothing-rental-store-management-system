package com.rentalshop.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "CHITIETBOOKING")
public class BookingDetail {

    @EmbeddedId
    private BookingDetailId id = new BookingDetailId();

    @ManyToOne(optional = false)
    @MapsId("bookingId")
    @JoinColumn(name = "MABOOKING", nullable = false)
    private Booking booking;

    @ManyToOne(optional = false)
    @MapsId("clothingId")
    @JoinColumn(name = "MAQA", nullable = false)
    private Clothing clothing;

    @Column(name = "SOLUONG", nullable = false)
    private Integer quantity;

    public BookingDetailId getId() {
        return id;
    }

    public void setId(BookingDetailId id) {
        this.id = id;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public Clothing getClothing() {
        return clothing;
    }

    public void setClothing(Clothing clothing) {
        this.clothing = clothing;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
