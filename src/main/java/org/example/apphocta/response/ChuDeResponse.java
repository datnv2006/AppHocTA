package org.example.apphocta.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChuDeResponse {
    private Long id;
    private String ten;
    private String moTa;
    private String icon;
}
