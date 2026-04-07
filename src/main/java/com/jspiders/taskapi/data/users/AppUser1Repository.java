package com.jspiders.taskapi.data.users;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUser1Repository extends JpaRepository<AppUser1,Long> {

    boolean existsByEmailOrMobile(String email,String mobile);
    boolean existsByMobile(String mobile);
    Optional<AppUser1> findByEmail(String email);
    Optional<AppUser1> findByName(String name);

    Optional<AppUser1> findByMobile(String mobile);
    boolean existsByEmailAndPassword(String email,String password);
    boolean existsByMobileAndPassword(String mobile,String password);
}
