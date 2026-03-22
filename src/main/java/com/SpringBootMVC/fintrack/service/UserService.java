package com.SpringBootMVC.fintrack.service;

import com.SpringBootMVC.fintrack.DTO.WebUser;
import com.SpringBootMVC.fintrack.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    User findUserByUserName(String username);

    void save(WebUser webUser);
}
