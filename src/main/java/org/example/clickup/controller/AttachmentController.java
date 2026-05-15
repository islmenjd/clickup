package org.example.clickup.controller;

import org.example.clickup.dto.AttachmentDto;
import org.example.clickup.model.Attachment;
import org.example.clickup.model.Result;
import org.example.clickup.service.AttachmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attachment")
public class AttachmentController {

    @Autowired
    AttachmentService attachmentService;

    @GetMapping
    public List<Attachment> all() {
        return attachmentService.getall();
    }

    @GetMapping("/{id}")
    public Attachment byid(@PathVariable Long id) {
        return attachmentService.byid(id);
    }

    @PostMapping
    public Result add(@RequestBody AttachmentDto attachmentDto) {
        return attachmentService.create(attachmentDto);
    }

    @PostMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody AttachmentDto attachmentDto) {
        return attachmentService.update(id, attachmentDto);
    }

    @DeleteMapping("/{id}")
    public Result del(@PathVariable Long id) {
        return attachmentService.delete(id);
    }
}