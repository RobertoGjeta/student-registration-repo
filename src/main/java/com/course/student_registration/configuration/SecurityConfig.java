package com.course.student_registration.configuration;

import com.course.student_registration.security.JwtAuthenticationFilter;
import com.course.student_registration.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    JwtAuthenticationFilter jwtAuthenticationFilter(AuthenticationService authenticationService) throws Exception {
        return new JwtAuthenticationFilter(authenticationService);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationFilter jwtAuthenticationFilter
    ) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET,"/api/v1/courses/**").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/v1/students/**").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/v1/users/**").permitAll()
                      //  .requestMatchers(HttpMethod.GET,"/api/v1/users/user").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/v1/auth").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/v1/students/add").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/v1/students/register").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/v1/courses/add").permitAll()
                        .requestMatchers(HttpMethod.PUT,"/api/v1/students/update/{id}" ).permitAll()
                        .requestMatchers(HttpMethod.PUT,"/api/v1/courses/update/{id}" ).permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/courses/delete/{id}").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/students/delete/{id}").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/users/delete/{id}").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/v1/users/add" ).permitAll()
                        .requestMatchers(HttpMethod.PUT,"/api/v1/users/update/{id}" ).permitAll()
                        .anyRequest().authenticated()
                )
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}
