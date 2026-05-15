package org.example.clickup.controller;

import org.example.clickup.dto.ViewDto;
import org.example.clickup.model.Result;
import org.example.clickup.model.View;
import org.example.clickup.service.ViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/view")
public class ViewController {

    @Autowired
    ViewService viewService;

    @GetMapping
    public List<View> all() {
        return viewService.getall();
    }

    @GetMapping("/{id}")
    public View byid(@PathVariable Long id) {
        return viewService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody ViewDto dto) {
        return viewService.create(dto);
    }

    @PostMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody ViewDto dto) {
        return viewService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public Result del(@PathVariable Long id) {
        return viewService.delete(id);
    }
}