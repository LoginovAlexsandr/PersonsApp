package com.example.personsapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // Открытый эндпоинт по заданию
                        .requestMatchers("/persons/by-city").permitAll()

                        // H2-консоль — открываем полностью
                        .requestMatchers("/h2-console", "/h2-console/**").permitAll()

                        // Всё остальное — только авторизованным
                        .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults())
                .logout(Customizer.withDefaults())

                // Правильно разрешаем фреймы для H2-консоли
                .headers(headers -> headers
                        .frameOptions(frame -> frame.sameOrigin())
                )

                // Отключаем CSRF только для H2-консоли (удобно при разработке)
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/h2-console/**")
                );

        return http.build();
    }
}