package com.ecommerce.gatway.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;


@Component
public class JwtUtils {
    @Value("${app.jwt.secret}")
    private String secret;
    private SecretKey key;
    @PostConstruct
    public void init() {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        /**application start hote hi JWT secrete  key ek hi bar me initialize ho jayegi,
         *  esse hr request pr key dubara se create nhi hoti and performance bhi better
         *  hoti h **/
    }

    public Claims extractClaims(String token){  /** This method verify token base on secrete key **/
      return  Jwts.parser().verifyWith(key)
              .build()
              .parseSignedClaims(token)
              .getPayload();
    }

    public boolean validateToken(String token){
        try {
            extractClaims(token);
            return true;
        }catch (Exception e){
            return false;
        }
    }
    public String getUserId(String token){
    return extractClaims(token).getSubject(); /**In claims's subject we had store user id**/
    }
    public String getRoll(String token){ /**In claims we had store role **/
        return extractClaims(token).get("role",String.class);

    }
    public String getEmail(String token){ /**In claims we had store email **/
        return extractClaims(token).get("email",String.class);
    }


}
