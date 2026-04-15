package org.example.apphocta.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CauHoiResponse {
    private Long id;
    private String noiDung;
    private String luaChonA;
    private String luaChonB;
    private String luaChonC;
    private String luaChonD;
    private Long tuVungId;
    private String tu;
}
