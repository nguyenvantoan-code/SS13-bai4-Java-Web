package com.re.hackathong.ss13.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.ArrayList;

@Entity
@Table(name = "prescriptions")
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Cấu hình Cascade để tự động lưu/xóa chi tiết
    // orphanRemoval = true: Xóa chi tiết khỏi list thì DB cũng xóa luôn bản ghi đó
    @OneToMany(mappedBy = "prescription",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true)
    private List<PrescriptionDetail> details = new ArrayList<>();

    // Helper method để thêm chi tiết (rất quan trọng trong quan hệ 2 chiều)
    public void addDetail(PrescriptionDetail detail) {
        details.add(detail);
        detail.setPrescription(this);
    }

    // ... Getter/Setter/Constructor
}