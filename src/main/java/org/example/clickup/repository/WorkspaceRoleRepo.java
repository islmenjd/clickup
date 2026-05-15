package org.example.clickup.repository;

import org.example.clickup.model.WorkspaceRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkspaceRoleRepo extends JpaRepository<WorkspaceRole, Long> {
}