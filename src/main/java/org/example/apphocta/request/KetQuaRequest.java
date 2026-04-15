package org.example.apphocta.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KetQuaRequest {
    private Long nguoiDungId;
    private Long cauHoiId;
    private String dapAnChon;
}
