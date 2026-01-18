package com.feature_flag_admin_service.feature_flag_admin_service.adapters.in.api;


import jakarta.validation.constraints.NotBlank;

public record FeatureFlagRequest(
        @NotBlank String featureKey,
        @NotBlank String clientId,
        boolean enabled
) {}