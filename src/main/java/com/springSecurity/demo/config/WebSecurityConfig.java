package com.springSecurity.demo.config;


import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
public class WebSecurityConfig {

    private final PasswordEncoder passwordEncoder;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
       return  http
               .authorizeHttpRequests(auth -> auth
                       .requestMatchers("/home/**").permitAll()
                       .requestMatchers("/admin/**").authenticated()
                       .requestMatchers("/doctors/**").hasRole("DOCTOR")
                       .anyRequest().authenticated()
               )
               .formLogin(Customizer.withDefaults())
               .build();
    }

    @Bean
    UserDetailsService userDetailsService(){
        UserDetails  user1= User.withUsername("admin")
                .password(passwordEncoder.encode("pass"))
                .roles("ADMIN")
                .build();

        UserDetails  user2= User.withUsername("doctor")
                .password(passwordEncoder.encode("pass"))
                .roles("DOCTOR")
                .build();




        return new InMemoryUserDetailsManager(user1,user2);
    }




}
