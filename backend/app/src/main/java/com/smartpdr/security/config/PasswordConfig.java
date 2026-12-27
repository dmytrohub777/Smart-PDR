package com.smartpdr.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        Argon2PasswordEncoder argon2Encoder =
                Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();

        BCryptPasswordEncoder bcryptEncoder =
                new BCryptPasswordEncoder();

        return new PasswordEncoder() {

            @Override
            public String encode(CharSequence rawPassword) {
                return argon2Encoder.encode(rawPassword);
            }

            @Override
            public boolean matches(
                    CharSequence rawPassword,
                    String encodedPassword
            ) {
                if (encodedPassword.startsWith("$2a$")
                        || encodedPassword.startsWith("$2b$")
                        || encodedPassword.startsWith("$2y$")) {
                    return bcryptEncoder.matches(rawPassword, encodedPassword);
                }

                return argon2Encoder.matches(rawPassword, encodedPassword);
            }
        };
    }
}