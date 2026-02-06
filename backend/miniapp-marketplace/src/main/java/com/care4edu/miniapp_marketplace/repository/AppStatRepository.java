package com.care4edu.miniapp_marketplace.repository;

import com.care4edu.miniapp_marketplace.entity.AppStat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppStatRepository extends JpaRepository<AppStat, Long> {
    Optional<AppStat> findByAppIdAndStatDate(Long appId, LocalDate statDate);
    List<AppStat> findByStatDateBetween(LocalDate start, LocalDate end);
}
