package com.example.laboratorio03.domain.dto.request;

import com.example.laboratorio03.common.Region;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateSpecimenRequest {
    private String name;
    private Region region;
    private Integer dangerLevel;
    private Boolean isFriendly;
}