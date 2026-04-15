package org.example.apphocta.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NguoiDungResponse {
    private Long id;
    private String email;
    private String hoTen;
    private Integer tongDiem;
    private String vaiTro;
    private LocalDateTime ngayTao;

}
