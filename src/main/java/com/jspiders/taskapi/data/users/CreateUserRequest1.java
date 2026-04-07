package com.jspiders.taskapi.data.users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class CreateUserRequest1 {
    @Length(min = 3,max = 45,message = "Name must be minimum 3 char and must be maximum 45 char")
    @NotBlank(message = "name cannot be empty")
    private String name;
    @Length(min = 10,max = 10,message = "Mobile number should be 10 digits")
    private String mobile;
    @Email
    private String email;
    @Length(min = 6,max = 15,message = "Password must be minimum 6 char and must be maximum 15 char")
    @NotBlank(message = "Password canot be empty")
    private String password;
}
