package com.ecommerce.user.mapper;

import com.ecommerce.user.dto.LoginResponseDTO;
import com.ecommerce.user.entity.User;
import org.springframework.stereotype.Component;

@Component
public class AuthMapper {

    public LoginResponseDTO toLoginResponse(User user, String token){
    return new LoginResponseDTO(token,"Bearer",user.getId(),user.getEmail(),user.getName());
    }
}
