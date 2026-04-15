package org.example.apphocta.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tu_vung")
public class TuVung {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tu")
    private String tu;

    @Column(name = "phat_am")
    private String phatAm;

    @Column(name = "nghia")
    private String nghia;

    @Column(name = "vi_du")
    private String viDu;

    @Column(name = "nghia_vi_du")
    private String nghiaViDu;

    @Column(name = "do_kho")
    private String doKho;

    @ManyToOne
    @JoinColumn(name = "chu_de_id")
    private ChuDe chuDe;
}
