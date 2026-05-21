package com.example.labo3pnc.mappers;

import com.example.labo3pnc.dto.request.CreateSpecimenRequest;
import com.example.labo3pnc.dto.request.UpdateSpecimenRequest;
import com.example.labo3pnc.dto.response.PageableResponse;
import com.example.labo3pnc.dto.response.SpecimenResponse;
import com.example.labo3pnc.entities.Specimen;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SpecimenMapper {

    public Specimen toEntityCreate(CreateSpecimenRequest request) {
        return Specimen.builder()
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public Specimen toEntityUpdate(UpdateSpecimenRequest request, UUID id) {
        return Specimen.builder()
                .id(id)
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public SpecimenResponse toDto(Specimen specimen) {
        return SpecimenResponse.builder()
                .id(specimen.getId())
                .name(specimen.getName())
                .region(specimen.getRegion())
                .dangerLevel(specimen.getDangerLevel())
                .isFriendly(specimen.getIsFriendly())
                .build();
    }


    // TODO: El estudiante deberá agregar aquí el método para mapear un Page<Specimen> a Page<SpecimenResponse>
    // pista: utilizando .map(this::toDto)
    public Page<SpecimenResponse> toDtoPage(Page<Specimen> page) {
        return page.map(this::toDto);
    }

    public PageableResponse<SpecimenResponse> toPageableResponse(Page<Specimen> page) {
        return PageableResponse.<SpecimenResponse>builder()
                .content(toDtoPage(page).getContent())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }
}