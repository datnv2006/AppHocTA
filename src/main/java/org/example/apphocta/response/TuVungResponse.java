package org.example.apphocta.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TuVungResponse {
    private Long id;
    private String tu;
    private String phatAm;
    private String nghia;
    private String viDu;
    private String nghiaViDu;
    private String doKho;
    private Long chuDeId;
    private String tenChuDe;
}
