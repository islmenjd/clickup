package org.example.clickup.service;

import org.example.clickup.dto.Userdto;
import org.example.clickup.dto.WorkSpaceDto;
import org.example.clickup.model.Result;
import org.example.clickup.model.User;
import org.example.clickup.model.WorkSpace;
import org.example.clickup.repository.UserRepo;
import org.example.clickup.repository.WorkSpaceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkSpaceService {

    @Autowired
    WorkSpaceRepo workSpaceRepo;
    @Autowired
    private UserRepo userRepo;

    //read
    public List<WorkSpace> getall() {
        return workSpaceRepo.findAll();
    }
    //read by id
    public WorkSpace byid(Long id) {
        return workSpaceRepo.findById(id).get();

    }
    //create
    public Result create(WorkSpaceDto workSpaceDto) {
        WorkSpace workSpace = new WorkSpace();

        workSpace.setName(workSpaceDto.getName());
        workSpace.setColor(workSpaceDto.getColor());
        workSpace.setOwnerid(workSpaceDto.getOwnerid());
        workSpace.setInitialletter(workSpaceDto.getInitialletter());
        workSpace.setAvatarid(workSpaceDto.getAvatarid());

        workSpaceRepo.save(workSpace);
        return new Result("Saqlandi", true);
    }
    //update
    public Result update(Long id, WorkSpaceDto workSpaceDto) {
        Optional<WorkSpace> spaceOptional = workSpaceRepo.findById(id);
        if (spaceOptional.isPresent()){
            WorkSpace workSpace = spaceOptional.get();

            workSpace.setName(workSpaceDto.getName());
            workSpace.setColor(workSpaceDto.getColor());
            workSpace.setOwnerid(workSpaceDto.getOwnerid());
            workSpace.setInitialletter(workSpaceDto.getInitialletter());
            workSpace.setAvatarid(workSpaceDto.getAvatarid());

            workSpaceRepo.save(workSpace);

            return new Result("O'zgartirildi", true);

        }
        return new Result("Id topilmadi", false);
    }

    //delete
    public Result delete(Long id) {
        Optional<WorkSpace> workSpaceOptional = workSpaceRepo.findById(id);
        if (workSpaceOptional.isPresent()) {
            WorkSpace workSpace = workSpaceOptional.get();
            workSpaceRepo.delete(workSpace);
            return new Result("Deleted", true);
        }
        return new Result("Id topilmadi", false);
    }
}
