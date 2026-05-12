package com.re.hackathong.ss13.entity;

import javax.persistence.*;

@Entity
@Table(name = "medicines") // Yêu cầu: tên bảng viết thường, số nhiều
public class Medicine {

    @Id // Bắt buộc phải có định danh
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tự động tăng ID trong MySQL/PostgreSQL
    private Long id;

    @Column(name = "name", nullable = false, length = 100) // Ràng buộc không được để trống
    private String name;

    @Column(name = "unit")
    private String unit;
    // Trong file Medicine.java
    @Column(name = "expiry_date")
    private LocalDate expiryDate; // Sử dụng LocalDate cho ngày tháng
    // Hibernate yêu cầu phải có Constructor mặc định (no-args constructor)
    public Medicine() {
    }

    public Medicine(String name, String unit) {
        this.name = name;
        this.unit = unit;
    }

    // Getter và Setter (Bắt buộc để Hibernate có thể truy cập dữ liệu)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}