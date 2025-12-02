package ir.maktabsharif.busticketreservation.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
//@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests
                        (auth -> auth
                                .requestMatchers("/").permitAll()
                                .requestMatchers("/api/v1/bus-trip/**").permitAll()
                                .requestMatchers("/api/v1/user/register").permitAll()
                                .requestMatchers("/api/v1/ticket/**").hasRole("USER")
                                .requestMatchers("/api/v1/user/**").hasRole("USER")
                                .anyRequest().authenticated()
                        )
                .formLogin(Customizer.withDefaults())
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                );

        http.headers(
                c -> c.frameOptions(
                        HeadersConfigurer.FrameOptionsConfig::sameOrigin));
        return http.build();
    }
}
