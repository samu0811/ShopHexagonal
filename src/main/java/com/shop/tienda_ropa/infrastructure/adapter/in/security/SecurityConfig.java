package com.shop.tienda_ropa.infrastructure.adapter.in.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/error", "/carrito/**", "/usuarios/login",
                                "/favicon.ico", "/usuarios/nuevo", "/usuarios/guardar", "/css/**", "/js/**",
                                "/images/**")
                        .permitAll()
                        .requestMatchers("/admin/**", "/usuarios", "/usuarios/eliminar/**").hasRole("ADMIN")
                        .requestMatchers("/productos/nuevo", "/productos/editar/**", "/productos/guardar",
                                "/productos/eliminar/**")
                        .hasRole("ADMIN")
                        .requestMatchers("/categorias/nuevo", "/categorias/editar/**", "/categorias/guardar",
                                "/categorias/eliminar/**")
                        .hasRole("ADMIN")
                        .requestMatchers("/productos/**", "/categorias/**").permitAll()
                        .requestMatchers("/pedids/**").authenticated()
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/usuarios/login")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .defaultSuccessUrl("/", true)
                        .permitAll())
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/usuarios/login?logout")
                        .permitAll());

        return http.build();
    }
}
