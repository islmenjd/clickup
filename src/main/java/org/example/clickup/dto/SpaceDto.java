package org.example.clickup.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SpaceDto {
    private String name;
    private String color;
    private Long workspaceid;
    private String initialletter;
    private Long iconid;
    private Long avatarid;
    private Long ownerid;
    private String accesstype;
}