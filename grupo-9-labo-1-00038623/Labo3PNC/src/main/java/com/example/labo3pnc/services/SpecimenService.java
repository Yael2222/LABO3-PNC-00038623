package com.example.labo3pnc.services;

import com.example.labo3pnc.dto.request.CreateSpecimenRequest;
import com.example.labo3pnc.dto.request.UpdateSpecimenRequest;
import com.example.labo3pnc.dto.response.PageableResponse;
import com.example.labo3pnc.dto.response.SpecimenResponse;

import java.util.UUID;

public interface SpecimenService {

    PageableResponse<SpecimenResponse> getAllSpecimens(
            int page, int size, String sortBy, String sortOrder);

    SpecimenResponse getSpecimenById(UUID id);

    SpecimenResponse createSpecimen(CreateSpecimenRequest request);

    SpecimenResponse updateSpecimen(UUID id, UpdateSpecimenRequest request);

    SpecimenResponse deleteSpecimen(UUID id);
}
