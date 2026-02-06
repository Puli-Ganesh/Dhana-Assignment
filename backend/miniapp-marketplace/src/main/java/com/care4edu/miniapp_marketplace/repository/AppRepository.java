package com.care4edu.miniapp_marketplace.repository;

import com.care4edu.miniapp_marketplace.entity.App;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppRepository extends JpaRepository<App, Long> {}
