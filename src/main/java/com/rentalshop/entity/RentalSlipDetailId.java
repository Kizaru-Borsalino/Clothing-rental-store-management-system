package com.rentalshop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class RentalSlipDetailId implements Serializable {

    @Column(name = "MAPT")
    private Long rentalSlipId;

    @Column(name = "MAQA")
    private Long clothingId;

    public Long getRentalSlipId() { return rentalSlipId; }
    public void setRentalSlipId(Long rentalSlipId) { this.rentalSlipId = rentalSlipId; }
    public Long getClothingId() { return clothingId; }
    public void setClothingId(Long clothingId) { this.clothingId = clothingId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RentalSlipDetailId that)) return false;
        return Objects.equals(rentalSlipId, that.rentalSlipId) && Objects.equals(clothingId, that.clothingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rentalSlipId, clothingId);
    }
}
