package com.feature_flag_admin_service.feature_flag_admin_service.domain;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@EqualsAndHashCode
@ToString
public final class FeatureKey {

    private final String value;

    public FeatureKey(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("FeatureKey cannot be null or blank");
        }
        this.value = value;
    }
}

