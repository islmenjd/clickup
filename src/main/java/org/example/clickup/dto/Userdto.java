package org.example.clickup.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Userdto {
    private String fullname;
    @Column(nullable = false, unique = true)
    private String email;
    private String password;
    private String color;
    private String initialletter;
    private Long avatarid;
}
