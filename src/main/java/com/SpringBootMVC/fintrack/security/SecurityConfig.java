package com.SpringBootMVC.fintrack.security;

import com.SpringBootMVC.fintrack.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
public class SecurityConfig {

    //  Password Encoder
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //  Authentication Provider
    @Bean
    public DaoAuthenticationProvider authenticationProvider(UserService userService) {
        DaoAuthenticationProvider auth = new DaoAuthenticationProvider();
        auth.setUserDetailsService(userService);
        auth.setPasswordEncoder(passwordEncoder());
        return auth;
    }

    //  Security Configuration
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationSuccessHandler customAuthenticationSuccessHandler) throws Exception {

        http
            //  Disable CSRF for simplicity (form login)
            .csrf(csrf -> csrf.disable())

            //  Authorization rules
            .authorizeHttpRequests(config -> config
                    .requestMatchers(
                            "/", 
                            "/showLoginPage",
                            "/showRegistrationForm",
                            "/processRegistration",
                            "/css/**",
                            "/js/**",
                            "/assets/**"
                    ).permitAll()
                    .anyRequest().authenticated()
            )

            .formLogin(form -> form
        .loginPage("/showLoginPage")
        .loginProcessingUrl("/authenticateTheUser")
        .successHandler(customAuthenticationSuccessHandler) // ✅ MUST
        .permitAll()
)


            //  Logout configuration
            .logout(logout -> logout
                    .logoutUrl("/logout")
                    .logoutSuccessUrl("/showLoginPage")
                    .permitAll()
            );

        return http.build();
    }
}