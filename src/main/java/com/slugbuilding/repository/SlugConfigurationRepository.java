package com.slugbuilding.repository;

import com.slugbuilding.domain.SlugConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SlugConfigurationRepository extends JpaRepository<SlugConfiguration, Long> {

    Optional<SlugConfiguration> findByParamName(String paramName);
}

