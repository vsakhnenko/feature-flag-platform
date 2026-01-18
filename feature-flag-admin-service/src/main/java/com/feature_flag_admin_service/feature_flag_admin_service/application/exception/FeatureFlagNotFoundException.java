package com.feature_flag_admin_service.feature_flag_admin_service.application.exception;

import com.feature_flag_admin_service.feature_flag_admin_service.domain.ClientId;
import com.feature_flag_admin_service.feature_flag_admin_service.domain.FeatureKey;

public class FeatureFlagNotFoundException extends RuntimeException {
    public FeatureFlagNotFoundException(ClientId clientId, FeatureKey key) {
        super("Feature flag not found for client=" + clientId + ", key=" + key);
    }
}
