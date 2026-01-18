package com.feature_flag_admin_service.feature_flag_admin_service.adapters.out.persistence;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "feature_flag")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class FeatureFlagJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String featureKey;

    @Column(nullable = false)
    private String clientId;

    @Column(nullable = false)
    private boolean enabled;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    public FeatureFlagJpaEntity(
            String featureKey,
            String clientId,
            boolean enabled,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.featureKey = featureKey;
        this.clientId = clientId;
        this.enabled = enabled;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public void updateEnabled(boolean enabled, Instant updatedAt) {
        this.enabled = enabled;
        this.updatedAt = updatedAt;
    }
}

