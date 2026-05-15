package org.example.clickup.controller;

import org.example.clickup.dto.ClickAppsDto;
import org.example.clickup.model.ClickApps;
import org.example.clickup.model.Result;
import org.example.clickup.service.ClickAppsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/click-apps")
public class ClickAppsController {

    @Autowired
    ClickAppsService clickAppsService;

    @GetMapping
    public List<ClickApps> all() {
        return clickAppsService.getall();
    }

    @GetMapping("/{id}")
    public ClickApps byid(@PathVariable Long id) {
        return clickAppsService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody ClickAppsDto dto) {
        return clickAppsService.create(dto);
    }

    @PostMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody ClickAppsDto dto) {
        return clickAppsService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public Result del(@PathVariable Long id) {
        return clickAppsService.delete(id);
    }
}