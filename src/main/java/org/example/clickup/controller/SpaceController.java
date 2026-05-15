package org.example.clickup.controller;

import org.example.clickup.dto.SpaceDto;
import org.example.clickup.model.Result;
import org.example.clickup.model.Space;
import org.example.clickup.service.SpaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/space")
public class SpaceController {

    @Autowired
    SpaceService spaceService;

    @GetMapping
    public List<Space> all() {
        return spaceService.getall();
    }

    @GetMapping("/{id}")
    public Space byid(@PathVariable Long id) {
        return spaceService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody SpaceDto spaceDto) {
        return spaceService.create(spaceDto);
    }

    @PostMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody SpaceDto spaceDto) {
        return spaceService.update(id, spaceDto);
    }

    @DeleteMapping("/{id}")
    public Result del(@PathVariable Long id){
        return spaceService.delete(id);
    }
}