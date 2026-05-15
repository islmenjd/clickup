package org.example.clickup.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.clickup.model.User;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkSpaceDto {
    private String name;
    private String color;
    private List<User> ownerid;
    private String initialletter;
    private Long avatarid;
}
