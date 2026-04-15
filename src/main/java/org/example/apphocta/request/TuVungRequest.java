package org.example.apphocta.request;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TuVungRequest {
    private String tu;
    private String phatAm;
    private String nghia;
    private String viDu;
    private String nghiaViDu;
    private String doKho;
    private Long chuDeId;

}
