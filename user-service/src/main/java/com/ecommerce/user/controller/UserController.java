package com.ecommerce.user.controller;

import com.ecommerce.user.dto.LoginRequestDto;
import com.ecommerce.user.dto.LoginResponseDTO;
import com.ecommerce.user.dto.UserCreateRequestDto;
import com.ecommerce.user.dto.UserResponseDto;
import com.ecommerce.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("test")
    public String getData(){
        return "Testing user service.........";
    }

    @GetMapping("test1")
    public String getData11(){
        return "Testing user service.........111";
    }

    /**
     * @Valid:- whatever validation use in UserCreateRequestDto like Notnull,Email, Size,
     * it will activate validation for UserCreateRequestDto and validate in RequestBody,if any validation failed
     * it will return 400 plus bed request error message return
     **/
    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@Valid @RequestBody UserCreateRequestDto dto) {
        System.out.println("UserCreateRequestDto---------------------"+dto);
        UserResponseDto responseDto = userService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDto dto) {
        LoginResponseDTO responseDTO = userService.login(dto);
        return ResponseEntity.ok(responseDTO);

    }

    /**
     * Authentication:-authentication object current loged-in user ki information rakhta h,
     * ye filetr me create kiya h and security context holder me save kiya h,
     * security context se Controller me inject hota h
     * ese controller me mentioned krna jarury nahi hota, esko hta dege, fir bhi background me ye controller authentication object rkhta h
     * authentication object hr request me available hota h.
     **/

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable("id") Long userId, Authentication authentication) {
        UserResponseDto userResponseDto = userService.getById(userId);
        return ResponseEntity.ok(userResponseDto);

    }

}
