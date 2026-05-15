package org.example.clickup.controller;

import org.example.clickup.dto.WorkspaceRoleDto;
import org.example.clickup.model.Result;
import org.example.clickup.model.WorkspaceRole;
import org.example.clickup.service.WorkspaceRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workspace-role")
public class WorkspaceRoleController {

    @Autowired
    WorkspaceRoleService workspaceRoleService;

    @GetMapping
    public List<WorkspaceRole> all() {
        return workspaceRoleService.getall();
    }

    @GetMapping("/{id}")
    public WorkspaceRole byid(@PathVariable Long id) {
        return workspaceRoleService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody WorkspaceRoleDto dto) {
        return workspaceRoleService.create(dto);
    }

    @PostMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody WorkspaceRoleDto dto) {
        return workspaceRoleService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public Result del(@PathVariable Long id) {
        return workspaceRoleService.delete(id);
    }
}