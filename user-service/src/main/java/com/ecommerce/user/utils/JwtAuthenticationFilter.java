package com.ecommerce.user.utils;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        final String authHeader = request.getHeader("Authorization");
        log.info("authHeader--------------------------"+authHeader);
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            final String token = authHeader.substring(7);

            try {
                jwtUtil.validateToken(token);
                Long userId=jwtUtil.getUserIdFromToken(token);

                /**Authentication object create below, this is under security dependency **/
                UsernamePasswordAuthenticationToken unamePassAuthToken=new UsernamePasswordAuthenticationToken(userId,null, Collections.emptyList()); /** need to pass three things 1. Principle, 2. Crediantial, 3. Authorities **/
               /**Authentication abject set in security context.**/
                SecurityContextHolder.getContext().setAuthentication(unamePassAuthToken); /** eske through pure application ko pta rhega ki konsa user login h **/
                log.info("authHeader--------------------------"+authHeader);
            }catch (Exception e){
                SecurityContextHolder.clearContext();
            }
        }

        filterChain.doFilter(request,response);
    }
}
