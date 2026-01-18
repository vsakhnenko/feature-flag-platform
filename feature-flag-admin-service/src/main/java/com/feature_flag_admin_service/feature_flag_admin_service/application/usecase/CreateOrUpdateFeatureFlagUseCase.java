package com.feature_flag_admin_service.feature_flag_admin_service.application.usecase;

import com.feature_flag_admin_service.feature_flag_admin_service.application.command.CreateOrUpdateFeatureFlagCommand;
import com.feature_flag_admin_service.feature_flag_admin_service.application.port.FeatureFlagRepository;
import com.feature_flag_admin_service.feature_flag_admin_service.domain.ClientId;
import com.feature_flag_admin_service.feature_flag_admin_service.domain.FeatureFlag;
import com.feature_flag_admin_service.feature_flag_admin_service.domain.FeatureKey;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class CreateOrUpdateFeatureFlagUseCase {
    private final FeatureFlagRepository repository;

    public void execute(CreateOrUpdateFeatureFlagCommand command) {
        var key = new FeatureKey(command.featureKey());
        var clientId = new ClientId(command.clientId());

        var flag = repository
                .findByClientIdAndFeature(clientId, key)
                .orElseGet(() -> FeatureFlag.create(key, clientId, command.enabled()));

        flag.changeValue(command.enabled());

        repository.save(flag);
    }
}
