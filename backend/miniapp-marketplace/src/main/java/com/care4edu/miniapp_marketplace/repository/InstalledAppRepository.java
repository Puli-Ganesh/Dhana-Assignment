package com.care4edu.miniapp_marketplace.repository;

import com.care4edu.miniapp_marketplace.entity.InstalledApp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InstalledAppRepository extends JpaRepository<InstalledApp, Long> {
    Optional<InstalledApp> findByAppId(Long appId);
    long countByEnabledTrue();
    long countByEnabledFalse();
}
