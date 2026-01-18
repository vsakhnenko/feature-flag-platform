package com.feature_flag_admin_service.feature_flag_admin_service.domain;

import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class FeatureFlag {

    private final FeatureKey key;
    private final ClientId clientId;
    private boolean enabled;
    private final Instant createdAt;
    private Instant updatedAt;

    private FeatureFlag(
            FeatureKey key,
            ClientId clientId,
            boolean enabled,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.key = Objects.requireNonNull(key, "FeatureKey must not be null");
        this.clientId = Objects.requireNonNull(clientId, "ClientId must not be null");
        this.enabled = enabled;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static FeatureFlag create(
            FeatureKey key,
            ClientId clientId,
            boolean enabled
    ) {
        Instant now = Instant.now();
        return new FeatureFlag(key, clientId, enabled, now, now);
    }

    public static FeatureFlag rehydrate(
            FeatureKey key,
            ClientId clientId,
            boolean enabled,
            Instant createdAt,
            Instant updatedAt
    ) {
        return new FeatureFlag(key, clientId, enabled, createdAt, updatedAt);
    }

    public void changeValue(boolean newValue) {
        if (this.enabled == newValue) {
            return;
        }
        this.enabled = newValue;
        this.updatedAt = Instant.now();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FeatureFlag that)) return false;
        return key.equals(that.key) &&
                clientId.equals(that.clientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, clientId);
    }
}
