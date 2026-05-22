package com.example.laboratorio03.domain.dto.response.specimen;

import com.example.laboratorio03.common.Region;
import lombok.*;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpecimenResponse {
    private UUID id;
    private String name;
    private Region region;
    private Integer dangerLevel;
    private Boolean isFriendly;
}
