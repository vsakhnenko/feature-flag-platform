package com.feature_flag_admin_service.feature_flag_admin_service.application.port;

import com.feature_flag_admin_service.feature_flag_admin_service.domain.ClientId;
import com.feature_flag_admin_service.feature_flag_admin_service.domain.FeatureFlag;
import com.feature_flag_admin_service.feature_flag_admin_service.domain.FeatureKey;

import java.util.Optional;

public interface FeatureFlagRepository {
    Optional<FeatureFlag> findByClientIdAndFeature(ClientId clientId, FeatureKey featureKey);
    void save(FeatureFlag featureFlag);
}

