package com.ecommerce.user.service.impl;

import com.ecommerce.user.dto.LoginRequestDto;
import com.ecommerce.user.dto.LoginResponseDTO;
import com.ecommerce.user.dto.UserCreateRequestDto;
import com.ecommerce.user.dto.UserResponseDto;
import com.ecommerce.user.entity.User;
import com.ecommerce.user.exception.ResourceAlreadyExistException;
import com.ecommerce.user.exception.ResourceNotFoundException;
import com.ecommerce.user.mapper.AuthMapper;
import com.ecommerce.user.mapper.UserMapper;
import com.ecommerce.user.repository.UserRepository;
import com.ecommerce.user.service.UserService;
import com.ecommerce.user.utils.JwtUtil;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @NonNull
    private UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthMapper authMapper;

    @Override
    public UserResponseDto register(UserCreateRequestDto dto) {
         if (userRepository.existsByEmail(dto.getEmail())){
            throw new ResourceAlreadyExistException("Email already registered");
         }

         User user = userMapper.toEntity(dto);
         User saveUser = userRepository.save(user);
         UserResponseDto userResponseDto = userMapper.toUserResponseDto(saveUser);
         return userResponseDto;
    }

    @Override
    public LoginResponseDTO login(LoginRequestDto dto) {
        User user=userRepository.findByEmail(dto.getEmail()).orElseThrow(()-> new ResourceNotFoundException("Invalid Credential"));
        boolean matches = passwordEncoder.matches(dto.getPassword(),user.getPassword());//this will match password
         if (!matches){
             throw new ResourceNotFoundException("Invalid credentials");
         }
        String token = jwtUtil.generateToken(user.getId(),user.getEmail(),user.getRoles());
        return authMapper.toLoginResponse(user,token);
    }

    @Override
    public UserResponseDto getById(Long id) {
        User user= userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found. "+id));
        return userMapper.toUserResponseDto(user);
    }
}
