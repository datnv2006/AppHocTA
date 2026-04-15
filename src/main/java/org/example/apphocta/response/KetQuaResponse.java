package org.example.apphocta.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KetQuaResponse {
    private Long id;
    private Long cauHoiId;
    private String noiDung;
    private String dapAnChon;
    private String dapAnDung;
    private Boolean dungHaySai;
    private LocalDateTime thoiGianLam;
}
