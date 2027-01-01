package com.smartpdr.controller;

import com.smartpdr.material.dto.LearningMaterialRequest;
import com.smartpdr.material.dto.LearningMaterialResponse;
import com.smartpdr.material.service.LearningMaterialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/materials")
@RequiredArgsConstructor
public class AdminLearningMaterialController {

    private final LearningMaterialService learningMaterialService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LearningMaterialResponse createMaterial(
            @Valid @RequestBody LearningMaterialRequest request
    ) {
        return learningMaterialService.createMaterial(request);
    }

    @PutMapping("/{id}")
    public LearningMaterialResponse updateMaterial(
            @PathVariable UUID id,
            @Valid @RequestBody LearningMaterialRequest request
    ) {
        return learningMaterialService.updateMaterial(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMaterial(@PathVariable UUID id) {
        learningMaterialService.deleteMaterial(id);
    }
}
