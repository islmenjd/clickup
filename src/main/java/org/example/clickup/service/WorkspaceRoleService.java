package org.example.clickup.service;

import org.example.clickup.dto.WorkspaceRoleDto;
import org.example.clickup.model.Result;
import org.example.clickup.model.WorkspaceRole;
import org.example.clickup.repository.WorkspaceRoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkspaceRoleService {

    @Autowired
    WorkspaceRoleRepo workspaceRoleRepo;

    // get all
    public List<WorkspaceRole> getall() {
        return workspaceRoleRepo.findAll();
    }

    // get by id
    public WorkspaceRole byid(Long id) {
        return workspaceRoleRepo.findById(id).orElse(null);
    }

    // create
    public Result create(WorkspaceRoleDto dto) {
        WorkspaceRole role = new WorkspaceRole();
        role.setWorkspaceid(dto.getWorkspaceid());
        role.setName(dto.getName());
        role.setExtendsrole(dto.getExtendsrole());

        workspaceRoleRepo.save(role);
        return new Result("Saqlandi", true);
    }

    // update
    public Result update(Long id, WorkspaceRoleDto dto) {
        Optional<WorkspaceRole> optionalRole = workspaceRoleRepo.findById(id);
        if (optionalRole.isPresent()) {
            WorkspaceRole role = optionalRole.get();
            role.setWorkspaceid(dto.getWorkspaceid());
            role.setName(dto.getName());
            role.setExtendsrole(dto.getExtendsrole());

            workspaceRoleRepo.save(role);
            return new Result("O'zgartirildi", true);
        }
        return new Result("Id topilmadi", false);
    }

    // delete
    public Result delete(Long id) {
        if (workspaceRoleRepo.existsById(id)) {
            workspaceRoleRepo.deleteById(id);
            return new Result("Deleted", true);
        }
        return new Result("Id topilmadi", false);
    }
}