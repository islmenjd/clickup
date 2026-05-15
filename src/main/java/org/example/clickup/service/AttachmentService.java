package org.example.clickup.service;

import org.example.clickup.dto.AttachmentDto;
import org.example.clickup.model.Attachment;
import org.example.clickup.model.Result;
import org.example.clickup.repository.AttachmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AttachmentService {

    @Autowired
    AttachmentRepo attachmentRepo;

    public List<Attachment> getall() {
        return attachmentRepo.findAll();
    }

    public Attachment byid(Long id) {
        return attachmentRepo.findById(id).orElse(null);
    }

    public Result create(AttachmentDto attachmentDto) {
        Attachment attachment = new Attachment();
        attachment.setName(attachmentDto.getName());
        attachment.setOriginalname(attachmentDto.getOriginalname());
        attachment.setSize(attachmentDto.getSize());
        attachment.setContenttype(attachmentDto.getContenttype());

        attachmentRepo.save(attachment);
        return new Result("Saqlandi", true);
    }

    public Result update(Long id, AttachmentDto attachmentDto) {
        Optional<Attachment> optionalAttachment = attachmentRepo.findById(id);
        if (optionalAttachment.isPresent()) {
            Attachment attachment = optionalAttachment.get();
            attachment.setName(attachmentDto.getName());
            attachment.setOriginalname(attachmentDto.getOriginalname());
            attachment.setSize(attachmentDto.getSize());
            attachment.setContenttype(attachmentDto.getContenttype());

            attachmentRepo.save(attachment);
            return new Result("O'zgartirildi", true);
        }
        return new Result("Id topilmadi", false);
    }

    public Result delete(Long id) {
        if (attachmentRepo.existsById(id)) {
            attachmentRepo.deleteById(id);
            return new Result("Deleted", true);
        }
        return new Result("Id topilmadi", false);
    }
}