package org.example.clickup.controller;

import org.example.clickup.dto.IconDto;
import org.example.clickup.model.Icon;
import org.example.clickup.model.Result;
import org.example.clickup.service.IconService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/icon")
public class IconController {

    @Autowired
    IconService iconService;

    @GetMapping
    public List<Icon> all() {
        return iconService.getall();
    }

    @GetMapping("/{id}")
    public Icon byid(@PathVariable Long id) {
        return iconService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody IconDto iconDto) {
        return iconService.create(iconDto);
    }

    @PostMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody IconDto iconDto) {
        return iconService.update(id, iconDto);
    }

    @DeleteMapping("/{id}")
    public Result del(@PathVariable Long id) {
        return iconService.delete(id);
    }
}