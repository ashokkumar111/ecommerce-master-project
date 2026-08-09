package com.ecommerce.user.service;

import com.ecommerce.user.dto.LoginRequestDto;
import com.ecommerce.user.dto.LoginResponseDTO;
import com.ecommerce.user.dto.UserCreateRequestDto;
import com.ecommerce.user.dto.UserResponseDto;
import com.ecommerce.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

public interface UserService {


   UserResponseDto register(UserCreateRequestDto dto);

   LoginResponseDTO login(LoginRequestDto dto);

   UserResponseDto getById(Long id);
}
