package com.slugbuilding.repository;

import com.slugbuilding.domain.Slug;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SlugRepository extends JpaRepository<Slug, Long> {
}

