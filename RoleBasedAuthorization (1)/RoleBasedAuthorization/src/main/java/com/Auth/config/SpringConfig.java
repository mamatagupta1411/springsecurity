package com.Auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringConfig
{
    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

    //gives custom user
    @Bean
    public UserDetailsService userDetailsService()
    {
        UserDetails admin = User.builder()
                .username("mamata")
                .password(passwordEncoder().encode("1234"))
                .roles("ADMIN")
                .build();

        UserDetails poweruser = User.builder()
                .username("mamatapoweruser")
                .password(passwordEncoder().encode("5678"))
                .roles("POWERUSER")
                .build();

        UserDetails user = User.builder()
                .username("mamatauser")
                .password(passwordEncoder().encode("91011"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin,poweruser,user);
    }

    //for authorization
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity security) throws Exception
    {
        return security.csrf(csrf->csrf.disable())
                .authorizeHttpRequests(authorize->authorize
//                        .requestMatchers(HttpMethod.GET).hasRole("ADMIN")
//                        .requestMatchers(HttpMethod.GET).hasRole("USER") //if not used, accessed by all

                        .requestMatchers(HttpMethod.POST).hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT).hasRole("USER")
                        .requestMatchers(HttpMethod.DELETE).hasRole("POWERUSER")

                        .anyRequest()
                        .authenticated())
                .httpBasic(Customizer.withDefaults())
                .build();
    }
}
