package com.jspiders.taskapi.data.users;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="appusers1")
public class AppUser1 {

    @Id
    @Column(name="userId1",nullable = false,unique = true)
    private Long userId;
    @Column(name="name",length = 45,nullable = false)
    private String name;
    @Column(name="email",nullable = false,unique = true,length = 10)
    private String email;
    @Column(name = "password",nullable = false,length=35,unique = true)
    private String password;
    @Column(name="mobile",nullable = false,length = 10)
    private String mobile;


    @Column(name = "isActive",nullable = false)
    private boolean isActive;
}
