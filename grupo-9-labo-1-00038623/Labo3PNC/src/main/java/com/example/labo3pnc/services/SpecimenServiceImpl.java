package com.example.labo3pnc.services;

import com.example.labo3pnc.dto.request.CreateSpecimenRequest;
import com.example.labo3pnc.dto.request.UpdateSpecimenRequest;
import com.example.labo3pnc.dto.response.PageableResponse;
import com.example.labo3pnc.dto.response.SpecimenResponse;
import com.example.labo3pnc.entities.Specimen;
import com.example.labo3pnc.exceptions.ResourceNotFoundException;
import com.example.labo3pnc.mappers.SpecimenMapper;
import com.example.labo3pnc.repositories.SpecimenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SpecimenServiceImpl implements SpecimenService {

    private final SpecimenRepository specimenRepository;
    private final SpecimenMapper specimenMapper;

    @Override
    public PageableResponse<SpecimenResponse> getAllSpecimens(
            int page, int size, String sortBy, String sortOrder) {

        Sort sort = sortOrder.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Specimen> result = specimenRepository.findAll(pageable);

        if (result.isEmpty())
            throw new ResourceNotFoundException("No specimens are registered in Hyrule");

        return specimenMapper.toPageableResponse(result);
    }

    @Override
    public SpecimenResponse getSpecimenById(UUID id) {
        return specimenMapper.toDto(
                specimenRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Specimen not found in Sheikah Slate records"))
        );
    }

    @Override
    @Transactional
    public SpecimenResponse createSpecimen(CreateSpecimenRequest request) {
        Specimen saved = specimenRepository.save(
                specimenMapper.toEntityCreate(request)
        );
        return specimenMapper.toDto(saved);
    }

    @Override
    @Transactional
    public SpecimenResponse updateSpecimen(UUID id, UpdateSpecimenRequest request) {
        this.getSpecimenById(id);
        Specimen updated = specimenRepository.save(
                specimenMapper.toEntityUpdate(request, id)
        );
        return specimenMapper.toDto(updated);
    }

    @Override
    @Transactional
    public SpecimenResponse deleteSpecimen(UUID id) {
        SpecimenResponse existing = this.getSpecimenById(id);
        specimenRepository.deleteById(id);
        return existing;
    }
}
