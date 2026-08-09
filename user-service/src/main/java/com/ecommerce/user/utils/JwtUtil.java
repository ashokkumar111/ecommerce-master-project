package com.ecommerce.user.utils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
    /**
     * JwtUtil class will be, 1)Token generate 2)Token Validate 3)Get Id from Token which will come from client side
     **/

   // private final Key key;
    private final SecretKey key;
    private final long jwtExpiration;
    public JwtUtil(
            @Value("${app.jwt.secret}") String secret, @Value("${app.jwt.expiration}") long jwtExpiration) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.jwtExpiration = jwtExpiration;
    }
 public String generateToken(long userId, String email, String role){
       return Jwts.builder()
             .subject(String.valueOf(userId))
             .claim("email",email)
             .claim("role",role)
             .issuedAt(new Date(System.currentTimeMillis()))
               .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
                //.signWith(key, SignatureAlgorithm.HS256) //this for till JWT version 0.11.5,
                .signWith(key)
                .compact();

    }

    public Jws<Claims> validateToken(String token){
       return  Jwts.parser()
               .verifyWith(key)
               .build()
               .parseSignedClaims(token);
    }

    public Long getUserIdFromToken(String token){
        Claims claims=validateToken(token).getPayload();
        return Long.valueOf(claims.getSubject());
    }
}
