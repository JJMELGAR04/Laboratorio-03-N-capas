package com.example.laboratorio03.domain.dto.request;

import com.example.laboratorio03.common.Region;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateSpecimenRequest {

    @NotBlank(message = "The specimen name cannot be empty.")
    private String name;

    @NotNull(message = "The region of Hyrule must be specified.")
    private Region region;

    @NotNull(message = "Danger level is required.")
    @Positive(message = "Danger level must be greater than zero.")
    private Integer dangerLevel;

    @NotNull(message = "You must specify if the specimen is friendly.")
    private Boolean isFriendly;
}