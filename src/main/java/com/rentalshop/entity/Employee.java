package com.rentalshop.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "NHANVIEN")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MANV")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "MATK", nullable = false, unique = true)
    private Account account;

    @Column(name = "HOTEN", nullable = false, length = 100)
    private String fullName;

    @Column(name = "NGAYSINH")
    private LocalDate birthDate;

    @Column(name = "GIOITINH", length = 10)
    private String gender;

    @Column(name = "SDT", length = 15)
    private String phone;

    @Column(name = "DIACHI", length = 255)
    private String address;

    @Column(name = "CHUCVU", length = 100)
    private String position;

    @Enumerated(EnumType.STRING)
    @Column(name = "TRANGTHAI", nullable = false, length = 20)
    private RecordStatus status = RecordStatus.ACTIVE;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public RecordStatus getStatus() {
        return status;
    }

    public void setStatus(RecordStatus status) {
        this.status = status;
    }
}
