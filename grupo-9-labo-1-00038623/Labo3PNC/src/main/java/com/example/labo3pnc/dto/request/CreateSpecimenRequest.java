package com.example.labo3pnc.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSpecimenRequest {
    @NotBlank(message = "El nombre del Specimen no puede ser vacio.")
    private String name;

    @NotBlank(message = "La region de hyrule debe ser especificada.")
    private String region;

    @NotNull(message = "el nivel de peligro es requerido.")
    private Integer dangerLevel;

    @NotNull(message = "Debes especificar si es amistoso.")
    private Boolean isFriendly;
}
