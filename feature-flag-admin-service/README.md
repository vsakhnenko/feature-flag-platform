feature-flag-admin-service
└── src/main/java
└── com.example.featureflag
│
├── domain
│   ├── FeatureFlag.java          # Entity (business behavior)
│   ├── FeatureKey.java           # Value Object
│   └── ClientId.java             # Value Object
│
├── application
│   ├── CreateOrUpdateFeatureFlagUseCase.java
│   ├── CreateOrUpdateFeatureFlagInput.java
│   ├── FeatureFlagRepository.java     # Repository interface (port)
│   └── FeatureFlagOutputPort.java     # Event publisher interface (port)
│
├── adapters
│   ├── in
│   │   └── web
│   │       ├── FeatureFlagController.java
│   │       └── FeatureFlagRequest.java
│   │
│   └── out
│       ├── messaging
│       │   ├── KafkaFeatureFlagPublisher.java
│       │   └── FeatureFlagEventMapper.java
│       │
│       └── persistence
│           ├── JpaFeatureFlagRepository.java
│           ├── FeatureFlagJpaEntity.java
│           └── FeatureFlagEntityMapper.java
│
├── configuration
│   ├── BeanConfig.java            # Wiring use cases + ports
│   └── KafkaConfig.java
│
└── FeatureFlagAdminApplication.java


adapters/out/persistence
├── FeatureFlagJpaEntity.java        # @Entity
├── SpringDataFeatureFlagRepository.java  # extends JpaRepository
├── JpaFeatureFlagRepository.java    # implements application port
└── FeatureFlagEntityMapper.java