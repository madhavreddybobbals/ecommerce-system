/*
No need will code in authservice
 */

//package com.ecommerce.gateway.controller;
//
//import com.ecommerce.gateway.security.JwtUtil;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/auth")
//public class AuthController {
//
//    private final JwtUtil jwtUtil;
//
//    public AuthController(JwtUtil jwtUtil) {
//        this.jwtUtil = jwtUtil;
//    }
//
//    @PostMapping("/login")
//    public String login(@RequestParam String username) {
//
//        // In real app → validate from DB
//        String role = "USER";
//
//        return jwtUtil.generateToken(username, role);
//    }
//}
//
///*
//with out jwt
//Every request → login again ❌
//Server stores sessions ❌ (not scalable)
//
//with jwt idea
//User logs in once → gets TOKEN → sends token in every request
//
//structure
//HEADER.PAYLOAD.SIGNATURE
//
//payload
//
//{
//  "sub": "madhav",        // user
//  "role": "USER",        // authorization
//  "exp": 1710000000      // expiry
//}
//
//where jwt at system
//Client → API Gateway (JWT check) → Services
// */