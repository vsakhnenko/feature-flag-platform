package com.feature_flag_admin_service.feature_flag_admin_service.adapters.out.persistence;

import com.feature_flag_admin_service.feature_flag_admin_service.application.port.FeatureFlagRepository;
import com.feature_flag_admin_service.feature_flag_admin_service.domain.ClientId;
import com.feature_flag_admin_service.feature_flag_admin_service.domain.FeatureFlag;
import com.feature_flag_admin_service.feature_flag_admin_service.domain.FeatureKey;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class FeatureFlagPersistenceAdapter implements FeatureFlagRepository {
    private final JpaFeatureFlagRepository repository;


    @Override
    public Optional<FeatureFlag> findByClientIdAndFeature(
            ClientId clientId,
            FeatureKey featureKey
    ) {
        return repository
                .findByClientIdAndFeatureKey(clientId.getValue(), featureKey.getValue())
                .map(entity -> FeatureFlag.rehydrate(
                        new FeatureKey(entity.getFeatureKey()),
                        new ClientId(entity.getClientId()),
                        entity.isEnabled(),
                        entity.getCreatedAt(),
                        entity.getUpdatedAt()
                ));
    }

    @Override
    @Transactional
    public void save(FeatureFlag featureFlag) {
        var entity = repository
                .findByClientIdAndFeatureKey(
                        featureFlag.getClientId().getValue(),
                        featureFlag.getKey().getValue()
                )
                .orElseGet(() -> new FeatureFlagJpaEntity(
                        featureFlag.getKey().getValue(),
                        featureFlag.getClientId().getValue(),
                        featureFlag.isEnabled(),
                        featureFlag.getCreatedAt(),
                        featureFlag.getUpdatedAt()
                ));

        entity.updateEnabled(
                featureFlag.isEnabled(),
                featureFlag.getUpdatedAt()
        );

        repository.save(entity);
    }
}
