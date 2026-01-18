package com.feature_flag_admin_service.feature_flag_admin_service.adapters.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaFeatureFlagRepository extends JpaRepository<FeatureFlagJpaEntity, Long> {
    Optional<FeatureFlagJpaEntity> findByClientIdAndFeatureKey(String clientId, String featureKey);
}
