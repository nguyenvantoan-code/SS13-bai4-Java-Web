package com.re.hackathong.ss13.entity;

@Entity
@Table(name = "prescription_details")
public class PrescriptionDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id") // Tên cột khóa ngoại trong DB
    private Prescription prescription;

    private String medicineName;
    private int quantity;

    // ... Getter/Setter/Constructor
}