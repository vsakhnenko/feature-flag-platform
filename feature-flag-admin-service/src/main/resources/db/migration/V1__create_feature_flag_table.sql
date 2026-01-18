CREATE TABLE feature_flag (
          id BIGSERIAL PRIMARY KEY,

          feature_key VARCHAR(255) NOT NULL,
          client_id   VARCHAR(255) NOT NULL,

          enabled     BOOLEAN      NOT NULL,

          created_at  TIMESTAMP    NOT NULL,
          updated_at  TIMESTAMP    NOT NULL
);

CREATE UNIQUE INDEX ux_feature_flag_client_feature
    ON feature_flag (client_id, feature_key);
