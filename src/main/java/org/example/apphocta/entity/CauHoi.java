package org.example.apphocta.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cau_hoi")
public class CauHoi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "noi_dung")
    private String noiDung;

    @Column(name = "lua_chon_a")
    private String luaChonA;

    @Column(name = "lua_chon_b")
    private String luaChonB;

    @Column(name = "lua_chon_c")
    private String luaChonC;

    @Column(name = "lua_chon_d")
    private String luaChonD;

    @Column(name = "dap_an_dung")
    private String dapAnDung;

    @ManyToOne
    @JoinColumn(name = "tu_vung_id")
    private TuVung tuVung;
}
