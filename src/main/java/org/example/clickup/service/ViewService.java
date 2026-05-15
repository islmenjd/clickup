package org.example.clickup.service;

import org.example.clickup.dto.ViewDto;
import org.example.clickup.model.Result;
import org.example.clickup.model.View;
import org.example.clickup.repository.ViewRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ViewService {

    @Autowired
    ViewRepo viewRepo;

    public List<View> getall() {
        return viewRepo.findAll();
    }

    public View byid(Long id) {
        return viewRepo.findById(id).orElse(null);
    }

    public Result create(ViewDto dto) {
        View view = new View();
        view.setName(dto.getName());
        view.setIconid(dto.getIconid());

        viewRepo.save(view);
        return new Result("Saqlandi", true);
    }

    public Result update(Long id, ViewDto dto) {
        Optional<View> optionalView = viewRepo.findById(id);
        if (optionalView.isPresent()) {
            View view = optionalView.get();
            view.setName(dto.getName());
            view.setIconid(dto.getIconid());

            viewRepo.save(view);
            return new Result("O'zgartirildi", true);
        }
        return new Result("Id topilmadi", false);
    }

    public Result delete(Long id) {
        if (viewRepo.existsById(id)) {
            viewRepo.deleteById(id);
            return new Result("Deleted", true);
        }
        return new Result("Id topilmadi", false);
    }
}