package org.example.clickup.repository;

import org.example.clickup.model.WorkSpace;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkSpaceRepo extends JpaRepository<WorkSpace, Long> {
}
