package com.ecommerce.order.authservice.controller;

import com.ecommerce.order.authservice.dto.LoginRequest;
import com.ecommerce.order.authservice.dto.SignupRequest;
import com.ecommerce.order.authservice.security.jwtUtil;
import com.ecommerce.order.authservice.service.AuthService;
//import org.apache.catalina.User;
import com.ecommerce.order.authservice.entity.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;
    private final jwtUtil jwtUtil;

    public AuthController(AuthService service, jwtUtil jwtUtil) {
        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/signup")
    public String signup(@RequestBody SignupRequest request) {
        service.signup(request);
        return "User registered";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        User user = service.login(request);

       return jwtUtil.generateToken(user.getUsername(), user.getRole().name());
    }
    @PostMapping("/refresh")
    public String refresh(@RequestParam String refreshToken) {

        String username = jwtUtil.validateToken(refreshToken);

        return jwtUtil.generateToken(username, "USER");
    }
}
