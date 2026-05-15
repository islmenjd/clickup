package org.example.clickup.controller;

import org.example.clickup.dto.WorkSpaceDto;
import org.example.clickup.model.Result;
import org.example.clickup.model.WorkSpace;
import org.example.clickup.service.WorkSpaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/workspace")
public class WorkSpaceController {

    @Autowired
    WorkSpaceService workSpaceService;

    @GetMapping
    public List<WorkSpace> all() {
        return workSpaceService.getall();
    }

    @GetMapping("/{id}")
    public WorkSpace byid(@PathVariable Long id) {
        return workSpaceService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody WorkSpaceDto workSpaceDto) {
        Result result = workSpaceService.create(workSpaceDto);
        return result;
    }

    @PostMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody WorkSpaceDto workSpaceDto) {
        Result result = workSpaceService.update(id, workSpaceDto);
        return result;
    }

    @DeleteMapping("/{id}")
    public Result del(@PathVariable Long id){
        Result result = workSpaceService.delete(id);
        return result;
    }
}
