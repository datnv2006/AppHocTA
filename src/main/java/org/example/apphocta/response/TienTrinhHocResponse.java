package org.example.apphocta.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TienTrinhHocResponse {
    private Long id;
    private Long nguoiDungId;
    private String hoTen;
    private Long tuVungId;
    private String tu;
    private String nghia;
    private Integer soLanDung;
    private Integer soLanSai;
    private LocalDateTime lanOnGanNhat;
    private LocalDate ngayOnTiep;
}
