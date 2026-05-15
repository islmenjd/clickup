package org.example.clickup.service;

import org.example.clickup.dto.SpaceDto;
import org.example.clickup.model.Result;
import org.example.clickup.model.Space;
import org.example.clickup.repository.SpaceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SpaceService {

    @Autowired
    SpaceRepo spaceRepo;

    //read
    public List<Space> getall() {
        return spaceRepo.findAll();
    }

    //read by id
    public Space byid(Long id) {
        return spaceRepo.findById(id).orElse(null);
    }

    //create
    public Result create(SpaceDto spaceDto) {
        Space space = new Space();

        space.setName(spaceDto.getName());
        space.setColor(spaceDto.getColor());
        space.setWorkspaceid(spaceDto.getWorkspaceid());
        space.setInitialletter(spaceDto.getInitialletter());
        space.setIconid(spaceDto.getIconid());
        space.setAvatarid(spaceDto.getAvatarid());
        space.setOwnerid(spaceDto.getOwnerid());
        space.setAccesstype(spaceDto.getAccesstype());

        spaceRepo.save(space);
        return new Result("Saqlandi", true);
    }

    //update
    public Result update(Long id, SpaceDto spaceDto) {
        Optional<Space> spaceOptional = spaceRepo.findById(id);
        if (spaceOptional.isPresent()){
            Space space = spaceOptional.get();

            space.setName(spaceDto.getName());
            space.setColor(spaceDto.getColor());
            space.setWorkspaceid(spaceDto.getWorkspaceid());
            space.setInitialletter(spaceDto.getInitialletter());
            space.setIconid(spaceDto.getIconid());
            space.setAvatarid(spaceDto.getAvatarid());
            space.setOwnerid(spaceDto.getOwnerid());
            space.setAccesstype(spaceDto.getAccesstype());

            spaceRepo.save(space);
            return new Result("O'zgartirildi", true);
        }
        return new Result("Id topilmadi", false);
    }

    //delete
    public Result delete(Long id) {
        Optional<Space> spaceOptional = spaceRepo.findById(id);
        if (spaceOptional.isPresent()) {
            spaceRepo.deleteById(id);
            return new Result("Deleted", true);
        }
        return new Result("Id topilmadi", false);
    }
}