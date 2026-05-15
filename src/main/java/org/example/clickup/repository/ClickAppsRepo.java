package org.example.clickup.repository;

import org.example.clickup.model.ClickApps;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClickAppsRepo extends JpaRepository<ClickApps, Long> {
}