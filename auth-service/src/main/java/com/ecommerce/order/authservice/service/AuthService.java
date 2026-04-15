package com.ecommerce.order.authservice.service;

import com.ecommerce.order.authservice.dto.LoginRequest;
import com.ecommerce.order.authservice.dto.SignupRequest;
import com.ecommerce.order.authservice.entity.Role;
import com.ecommerce.order.authservice.repository.UserRepository;
//import org.apache.catalina.User;
import com.ecommerce.order.authservice.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    public void signup(SignupRequest request) {

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        repository.save(user);
    }

    public User login(LoginRequest request) {

        User user = repository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }
}
/*
| Task           | Auth Service | Gateway |
| -------------- | ------------ | ------- |
| Create user    | ✅            | ❌       |
| Login          | ✅            | ❌       |
| Generate JWT   | ✅            | ❌       |
| Validate JWT   | ❌            | ✅       |
| Route requests | ❌            | ✅       |
| Protect APIs   | ❌            | ✅       |

 */