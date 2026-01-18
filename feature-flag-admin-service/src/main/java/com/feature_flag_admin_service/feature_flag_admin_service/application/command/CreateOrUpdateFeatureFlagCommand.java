package com.feature_flag_admin_service.feature_flag_admin_service.application.command;

public record CreateOrUpdateFeatureFlagCommand(
        String featureKey,
        String clientId,
        boolean enabled
) {}