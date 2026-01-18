package com.feature_flag_admin_service.feature_flag_admin_service.application.port;

import com.feature_flag_admin_service.feature_flag_admin_service.domain.FeatureFlag;

public interface FeatureFlagEventPublisher {
    void publishChanged(FeatureFlag featureFlag);
}

