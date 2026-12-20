package com.pansiyon.pansiyon.config;

import com.pansiyon.pansiyon.model.Kullanici;
import com.pansiyon.pansiyon.repository.KullaniciRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/css/**", "/js/**").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/anasayfa", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .permitAll()
                );


        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(KullaniciRepository repo) {
        return username -> {
            Kullanici user = repo.findByKullaniciAdi(username)
                    .orElseThrow(() -> new UsernameNotFoundException("Kullanıcı yok!"));
            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getKullaniciAdi())
                    .password(user.getSifre())
                    .roles("ADMIN")
                    .build();
        };
    }


}