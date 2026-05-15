package org.example.clickup.service;

import org.example.clickup.dto.IconDto;
import org.example.clickup.model.Icon;
import org.example.clickup.model.Result;
import org.example.clickup.repository.IconRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IconService {

    @Autowired
    IconRepo iconRepo;

    public List<Icon> getall() {
        return iconRepo.findAll();
    }

    public Icon byid(Long id) {
        return iconRepo.findById(id).orElse(null);
    }

    public Result create(IconDto iconDto) {
        Icon iconObj = new Icon();
        iconObj.setAttachmentid(iconDto.getAttachmentid());
        iconObj.setColor(iconDto.getColor());
        iconObj.setInitialletter(iconDto.getInitialletter());
        iconObj.setIcon(iconDto.getIcon());

        iconRepo.save(iconObj);
        return new Result("Saqlandi", true);
    }

    public Result update(Long id, IconDto iconDto) {
        Optional<Icon> optionalIcon = iconRepo.findById(id);
        if (optionalIcon.isPresent()) {
            Icon iconObj = optionalIcon.get();
            iconObj.setAttachmentid(iconDto.getAttachmentid());
            iconObj.setColor(iconDto.getColor());
            iconObj.setInitialletter(iconDto.getInitialletter());
            iconObj.setIcon(iconDto.getIcon());

            iconRepo.save(iconObj);
            return new Result("O'zgartirildi", true);
        }
        return new Result("Id topilmadi", false);
    }

    public Result delete(Long id) {
        if (iconRepo.existsById(id)) {
            iconRepo.deleteById(id);
            return new Result("Deleted", true);
        }
        return new Result("Id topilmadi", false);
    }
}