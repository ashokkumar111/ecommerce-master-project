package com.ecommerce.user.config;

import com.ecommerce.user.utils.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    /** JwtUtil:-esme token ko generate and validate krne ke liye functionality add ki thi.
     *Other class is JwtAuthenticationFilter:-esme token ko validate krne wala filter implement kiya tha.
     * Ab hame third and important class SecurityConfig ki need hoti h, jo in dono class(JwtUtil,JwtAuthenticationFilter) ko Spring security me pluged-In krta h
     **/

    /**
     * SecurityConfig:-User service me security kese enable hoti h,
     * Jwt token validate kese hota h, Spring security request ko allow and block kese krta h. ye saara control esi class ke under hota h.
     * yadi SecurityConfig class nhi bnate to Jwt validate nhi hoga, Authentication configure nhi hogi, public & product API work nhi karegi
     **/

    private final JwtAuthenticationFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception { //need HttpSecurity
        http.csrf(csrf->csrf.disable()) /**because we dont use csrf in rest API**/
                .sessionManagement(sess->sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) /**because esme ham Token base authentication use kr rhe h, na ki session base.**/
                //.formLogin(form -> form.disable())
                //.httpBasic(basic -> basic.disable())
                .authorizeHttpRequests(auth->auth
                        .requestMatchers("/api/users/**","/actuator/**")
                        .permitAll().anyRequest().authenticated()  /**eske bad JwtAuthenticationFilter filter ko set kr dete h, ki kis place pr ye call hoga ye mentioned krna hota h.**/
                        )

                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class); /**Second perameter(UsernamePasswordAuthenticationFilter) se Spring security ko ye pta chlta h ki,  UsernamePasswordAuthenticationFilter se apko JWT filter ko hit krna h**/
        return http.build();
    }

}
