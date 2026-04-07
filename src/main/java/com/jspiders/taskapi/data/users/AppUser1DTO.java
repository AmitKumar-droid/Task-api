package com.jspiders.taskapi.data.users;


import lombok.Data;

@Data
public class AppUser1DTO {
    private Long userId;
    private String name;
    private String mobile;
    private String email;
    private boolean isActive;
}
