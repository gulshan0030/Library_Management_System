package com.codekerdos.librarymanagement.security;
//
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//                .csrf(csrf -> csrf.disable())   // IMPORTANT
//                .authorizeHttpRequests(auth -> auth
//                        .anyRequest().authenticated()
//                )
//                .formLogin(form -> form.permitAll())
//                .httpBasic(httpBasic -> {});
//
//        return http.build();
//    }
//}

//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;

//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//                .authorizeHttpRequests(auth -> auth
//                        // Public pages
//                        .requestMatchers(
//                                "/", "/home",
//                                "/login",
//                                "/css/**", "/js/**", "/images/**"
//                        ).permitAll()
//
//                        // Everything else needs login
//                        .anyRequest().authenticated()
//                )
//
//                // Custom login page
//                .formLogin(form -> form
//                        .loginPage("/login")
//                        .defaultSuccessUrl("/books", true)
//                        .permitAll()
//                )
//
//                // Logout config
//                .logout(logout -> logout
//                        .logoutUrl("/logout")
//                        .logoutSuccessUrl("/login?logout")
//                        .permitAll()
//                );
//
//        return http.build();
//    }
//
//    @Bean
//    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
//
//        UserDetails user = User.builder()
//                .username("user")
//                .password(passwordEncoder.encode("user123"))
//                .roles("USER")
//                .build();
//
//        UserDetails admin = User.builder()
//                .username("admin")
//                .password(passwordEncoder.encode("admin123"))
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(user, admin);
//    }
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//}


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SecurityConfig is a Spring Security configuration class that defines the security settings for the library management system.
 * It configures URL access rules, login/logout behavior, and in-memory user details for authentication.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        // ===== PUBLIC PAGES =====
                        .requestMatchers(
                                "/", "/home",
                                "/login",
                                "/css/**", "/js/**", "/images/**"
                        ).permitAll()

                        // ===== USER & ADMIN CAN VIEW BOOKS =====
                        .requestMatchers(
                                "/books",
                                "/books/view/**",
                                "/books/search",
                                "/books/category"
                        ).hasAnyRole("USER", "ADMIN")

                        // ===== ONLY ADMIN CAN MODIFY DATA =====
                        .requestMatchers(
                                "/books/add",
                                "/books/save",
                                "/books/edit/**",
                                "/books/update/**",
                                "/books/delete/**"
                        ).hasRole("ADMIN")

                        // ===== DENY ACCESS COMPLETELY =====
                        .requestMatchers("/admin/secret").denyAll()

                        // ===== EVERYTHING ELSE =====
                        .anyRequest().authenticated()
                )

                // ===== LOGIN CONFIG =====
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/books", true)
                        .permitAll()
                )

                // ===== LOGOUT CONFIG =====
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }

    // ===== IN-MEMORY USERS =====
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {

        UserDetails user = User.builder()
                .username("user")
                .password(encoder.encode("user123"))
                .roles("USER")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(encoder.encode("admin123"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
