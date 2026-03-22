package com.SpringBootMVC.fintrack.service;

import com.SpringBootMVC.fintrack.DTO.CustomUserDetails;
import com.SpringBootMVC.fintrack.DTO.WebUser;
import com.SpringBootMVC.fintrack.entity.Client;
import com.SpringBootMVC.fintrack.entity.Role;
import com.SpringBootMVC.fintrack.entity.User;
import com.SpringBootMVC.fintrack.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

    private UserRepository userRepository;
    private RoleService roleService;
    private ClientService clientService;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository,
                           RoleService roleService,
                           ClientService clientService,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleService = roleService;
        this.clientService = clientService;
        this.passwordEncoder = passwordEncoder;
    }

    //  FIXED (Optional handling)
    @Override
    public User findUserByUserName(String username) {
        return userRepository.findByUserName(username)
                .orElse(null);
    }

    @Transactional
    @Override
    public void save(WebUser webUser) {

        Client client = new Client();
        client.setFirstName(webUser.getFirstName());
        client.setLastName(webUser.getLastName());
        client.setEmail(webUser.getEmail());

        User user = new User();
        user.setUserName(webUser.getUsername());

        //  IMPORTANT (password encoding)
        user.setPassword(passwordEncoder.encode(webUser.getPassword()));

        user.setClient(client);
        user.setEnabled(true);

        user.setRoles(Arrays.asList(
                roleService.findRoleByName("ROLE_STANDARD")
        ));

        userRepository.save(user);
    }

    //  REQUIRED for Spring Security
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new CustomUserDetails(
                user.getUserName(),
                user.getPassword(),
                mapRolesToAuthorities(user.getRoles()),
                user.getClient().getId()
        );
    }

    //  FIXED naming
    private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Collection<Role> roles) {
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());
    }
}