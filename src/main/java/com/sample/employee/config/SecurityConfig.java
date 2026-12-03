package com.sample.employee.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.builder().username("XYZ").password(passwordEncoder().encode("XYZ123")).roles("admin","user").build();

        UserDetails admin=User.builder().username("Admin").password(passwordEncoder().encode("Admin123")).roles("admin").build();
        return new InMemoryUserDetailsManager(user,admin);

    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(authorizeRequests -> authorizeRequests
                .requestMatchers(HttpMethod.GET,"employee/fetch-all").hasAnyRole("admin","user")
                .requestMatchers(HttpMethod.POST,"employee/add").hasRole("admin")
                .requestMatchers(HttpMethod.PUT,"employee/update/{id}").hasRole("admin")
                .requestMatchers(HttpMethod.DELETE,"employee/delete/{id}").hasRole("admin")
                .anyRequest().authenticated()).httpBasic(Customizer.withDefaults());
        return http.build();
    }
}