package com.feature_flag_admin_service.feature_flag_admin_service.adapters.in.api;

import com.feature_flag_admin_service.feature_flag_admin_service.application.command.CreateOrUpdateFeatureFlagCommand;
import com.feature_flag_admin_service.feature_flag_admin_service.application.usecase.CreateOrUpdateFeatureFlagUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/featureflag")
@RequiredArgsConstructor
public class FeatureFlagController {

    private final CreateOrUpdateFeatureFlagUseCase useCase;

    @PostMapping
    public ResponseEntity<Void> createOrUpdate(@Valid @RequestBody FeatureFlagRequest request) {

        var command = new CreateOrUpdateFeatureFlagCommand(
                        request.featureKey(),
                        request.clientId(),
                        request.enabled()
                );

        useCase.execute(command);

        return ResponseEntity.ok().build();
    }
}