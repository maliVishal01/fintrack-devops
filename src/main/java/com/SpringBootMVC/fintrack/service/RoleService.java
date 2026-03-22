package com.SpringBootMVC.fintrack.service;

import com.SpringBootMVC.fintrack.entity.Role;

public interface RoleService{
    Role findRoleByName(String name);
}
