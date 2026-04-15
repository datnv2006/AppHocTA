package org.example.apphocta.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ket_qua")
public class KetQua {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dap_an_chon")
    private String dapAnChon;

    @Column(name = "dung_hay_sai")
    private Boolean dungHaySai;

    @Column(name = "thoi_gian_lam")
    private LocalDateTime thoiGianLam;

    @ManyToOne
    @JoinColumn(name = "nguoi_dung_id")
    private NguoiDung nguoiDung;

    @ManyToOne
    @JoinColumn(name = "cau_hoi_id")
    private CauHoi cauHoi;
}
