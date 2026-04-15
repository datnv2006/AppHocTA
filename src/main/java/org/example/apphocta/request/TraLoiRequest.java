package org.example.apphocta.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TraLoiRequest {
    private Long tuVungId;
    private boolean dung;
}
