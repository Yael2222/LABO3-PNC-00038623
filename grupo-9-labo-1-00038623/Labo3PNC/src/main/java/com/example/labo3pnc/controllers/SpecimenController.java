package com.example.labo3pnc.controllers;

import com.example.labo3pnc.dto.request.CreateSpecimenRequest;
import com.example.labo3pnc.dto.request.UpdateSpecimenRequest;
import com.example.labo3pnc.dto.response.GeneralResponse;
import com.example.labo3pnc.dto.response.PageableResponse;
import com.example.labo3pnc.dto.response.SpecimenResponse;
import com.example.labo3pnc.services.SpecimenServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/specimens")
@RequiredArgsConstructor
public class SpecimenController {

    private final SpecimenServiceImpl specimenService;

    private <T> ResponseEntity<GeneralResponse<T>> buildResponse(
            T data, String message, HttpStatus status, HttpServletRequest request) {
        return ResponseEntity.status(status).body(
                GeneralResponse.<T>builder()
                        .message(message)
                        .status(status.value())
                        .timestamp(LocalDateTime.now())
                        .path(request.getRequestURI())
                        .data(data)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<GeneralResponse<PageableResponse<SpecimenResponse>>> getAll(
            @RequestParam(defaultValue = "0")  int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc")  String sortOrder,
            HttpServletRequest request) {

        return buildResponse(
                specimenService.getAllSpecimens(page, size, sortBy, sortOrder),
                "Specimens retrieved successfully",
                HttpStatus.OK,
                request
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenResponse>> getById(
            @PathVariable UUID id, HttpServletRequest request) {
        return buildResponse(
                specimenService.getSpecimenById(id),
                "Specimen encontrado",
                HttpStatus.OK,
                request
        );
    }

    @PostMapping
    public ResponseEntity<GeneralResponse<SpecimenResponse>> create(
            @Valid @RequestBody CreateSpecimenRequest req,
            HttpServletRequest request) {
        return buildResponse(
                specimenService.createSpecimen(req),
                "Specimen registrado en Sheikah censo",
                HttpStatus.CREATED,
                request
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenResponse>> update(
            @PathVariable UUID id,
            @RequestBody UpdateSpecimenRequest req,
            HttpServletRequest request) {
        return buildResponse(
                specimenService.updateSpecimen(id, req),
                "Specimen actualizado",
                HttpStatus.OK,
                request
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenResponse>> delete(
            @PathVariable UUID id, HttpServletRequest request) {
        return buildResponse(
                specimenService.deleteSpecimen(id),
                "Specimen eliminado",
                HttpStatus.OK,
                request
        );
    }
}