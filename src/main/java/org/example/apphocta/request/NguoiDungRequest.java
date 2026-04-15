package org.example.apphocta.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NguoiDungRequest {
    private String email;
    private String matKhau;
    private String hoten;
}
