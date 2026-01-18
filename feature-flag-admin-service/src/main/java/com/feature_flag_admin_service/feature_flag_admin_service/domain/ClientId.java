package com.feature_flag_admin_service.feature_flag_admin_service.domain;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@EqualsAndHashCode
@ToString
public final class ClientId {

    private final String value;

    public ClientId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("ClientId cannot be null or blank");
        }
        this.value = value;
    }
}