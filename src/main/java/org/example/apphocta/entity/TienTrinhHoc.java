package org.example.apphocta.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tien_trinh_hoc")
public class TienTrinhHoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "so_lan_dung")
    private Integer soLanDung;

    @Column(name = "so_lan_sai")
    private Integer soLanSai;

    @Column(name = "lan_on_gan_nhat")
    private LocalDateTime lanOnGanNhat;

    @Column(name = "ngay_on_tiep")
    private LocalDate ngayOnTiep;

    @ManyToOne
    @JoinColumn(name = "nguoi_dung_id")
    private NguoiDung nguoiDung;

    @ManyToOne
    @JoinColumn(name = "tu_vung_id")
    private TuVung tuVung;
}
