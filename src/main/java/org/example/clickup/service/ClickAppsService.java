package org.example.clickup.service;

import org.example.clickup.dto.ClickAppsDto;
import org.example.clickup.model.ClickApps;
import org.example.clickup.model.Result;
import org.example.clickup.repository.ClickAppsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClickAppsService {

    @Autowired
    ClickAppsRepo clickAppsRepo;

    public List<ClickApps> getall() {
        return clickAppsRepo.findAll();
    }

    public ClickApps byid(Long id) {
        return clickAppsRepo.findById(id).orElse(null);
    }

    public Result create(ClickAppsDto dto) {
        ClickApps clickApps = new ClickApps();
        clickApps.setName(dto.getName());
        clickApps.setIconid(dto.getIconid());

        clickAppsRepo.save(clickApps);
        return new Result("Saqlandi", true);
    }

    public Result update(Long id, ClickAppsDto dto) {
        Optional<ClickApps> optionalClickApps = clickAppsRepo.findById(id);
        if (optionalClickApps.isPresent()) {
            ClickApps clickApps = optionalClickApps.get();
            clickApps.setName(dto.getName());
            clickApps.setIconid(dto.getIconid());

            clickAppsRepo.save(clickApps);
            return new Result("O'zgartirildi", true);
        }
        return new Result("Id topilmadi", false);
    }

    public Result delete(Long id) {
        if (clickAppsRepo.existsById(id)) {
            clickAppsRepo.deleteById(id);
            return new Result("Deleted", true);
        }
        return new Result("Id topilmadi", false);
    }
}