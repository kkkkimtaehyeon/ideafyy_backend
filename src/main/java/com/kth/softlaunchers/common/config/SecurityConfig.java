//package com.kth.softlaunchers.common.config;
//
//import com.kth.softlaunchers.entity.user.User;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(AbstractHttpConfigurer::disable)
//                .cors(cors -> cors.configure(http))
//                .authorizeHttpRequests(auth -> auth
//                                .requestMatchers("/api/auth/login", "/api/auth/signUp").permitAll()
//                                .requestMatchers(HttpMethod.GET, "/api/idea-categories", "/api/idea-stages", "/api/ideas/**").permitAll()
////                                .anyRequest().permitAll()
//                        .anyRequest().authenticated()
//                )
//                .formLogin(form -> form
//                        .loginProcessingUrl("/api/auth/login") // POST /login 처리
//                        .usernameParameter("email")
//                        .passwordParameter("password")
//                        .successHandler((request, response, authentication) -> {
//                            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
//                            User user = userDetails.getUser();
//
//                            String json = """
//                                    {
//                                        "id": %d,
//                                        "email": "%s",
//                                        "name": "%s"
//                                    }
//                                    """.formatted(user.getId(), user.getEmail(), user.getUsername());
//
//                            response.setContentType("application/json");
//                            response.setCharacterEncoding("UTF-8");
//                            response.setStatus(200);
//                            response.getWriter().write(json);
//                        })
//                        .failureHandler((request, response, exception) -> {
//                            response.sendError(401, "Login Failed");
//                        })
//                )
//                .logout(logout -> logout
//                        .logoutUrl("/api/auth/logout")
//                        .logoutSuccessHandler((request, response, authentication) -> {
//                            response.setStatus(200);
//                        })
//                );
//
//        return http.build();
//    }
//}

package com.kth.softlaunchers.common.config;

import com.kth.softlaunchers.entity.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@RequiredArgsConstructor
@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
//                .cors(cors -> cors.configurationSource(corsConfigurationSource())) // ✅ 이 부분 변경
                .cors(cors -> cors.configure(http))
                .authorizeHttpRequests(auth -> auth
                                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                                .requestMatchers("/api/auth/login", "/api/auth/signUp").permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/idea-categories", "/api/idea-stages", "/api/ideas/**").permitAll()
//                                .anyRequest().permitAll()
                                .requestMatchers("/api/**").authenticated()
                                .anyRequest().permitAll()
                )
                .formLogin(form -> form
                        .loginProcessingUrl("/api/auth/login") // POST /login 처리
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .successHandler((request, response, authentication) -> {
                            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
                            User user = userDetails.getUser();

                            String json = """
                                    {
                                        "id": %d,
                                        "email": "%s",
                                        "name": "%s"
                                    }
                                    """.formatted(user.getId(), user.getEmail(), user.getUsername());

                            response.setContentType("application/json");
                            response.setCharacterEncoding("UTF-8");
                            response.setStatus(200);
                            response.getWriter().write(json);
                        })
                        .failureHandler((request, response, exception) -> {
                            response.sendError(401, "Login Failed");
                        })
                )
                .logout(logout -> logout
                        .logoutUrl("/api/auth/logout")
                        .logoutSuccessHandler((request, response, authentication) -> {
                            response.setStatus(200);
                        })
                )
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            // 인증되지 않은 사용자가 보호된 리소스에 접근할 때
                            // 로그인 페이지 HTML 대신 401 Unauthorized 에러를 반환합니다.
                            response.sendError(401, "Unauthorized");
                        })
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
