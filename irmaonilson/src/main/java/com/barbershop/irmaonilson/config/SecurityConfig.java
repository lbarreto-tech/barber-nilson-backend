package com.barbershop.irmaonilson.config;

import com.barbershop.irmaonilson.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    private final CorsConfigurationSource corsConfigurationSource;

    public SecurityConfig(JwtFilter jwtFilter, CorsConfigurationSource corsConfigurationSource) {
        this.jwtFilter = jwtFilter;
        this.corsConfigurationSource = corsConfigurationSource;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                //CORS
                .cors(cors -> cors.configurationSource(corsConfigurationSource))

                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth

                        // AUTH
                        .requestMatchers("/auth/**").permitAll()

                        // CLIENTES
                        .requestMatchers(HttpMethod.POST, "/clientes").permitAll()
                        .requestMatchers("/clientes/me").hasRole("CLIENTE")

                        // BARBEIROS
                        //.requestMatchers("/barbeiros/**").hasRole("BARBEIRO")
                        .requestMatchers(HttpMethod.GET, "/barbeiros").hasAnyRole("CLIENTE", "BARBEIRO")
                        .requestMatchers("/barbeiros/**").hasRole("BARBEIRO")

                        // SERVIÇOS
                        .requestMatchers(HttpMethod.GET, "/servicos").hasAnyRole("CLIENTE", "BARBEIRO")
                        .requestMatchers("/servicos/**").hasRole("BARBEIRO")

                        // AGENDAMENTOS
                        .requestMatchers("/agendamentos").hasAnyRole("CLIENTE", "BARBEIRO")
                        .requestMatchers("/agendamentos/**").hasAnyRole("CLIENTE", "BARBEIRO")

                        .anyRequest().authenticated()
                );

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
