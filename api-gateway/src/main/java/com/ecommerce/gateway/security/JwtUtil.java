package com.ecommerce.gateway.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;


/*
“Create an object (bean) of this class and manage it inside the Spring container.”
1. Automatic Object Creation (No new keyword)
2. Dependency Injection (Core Benefit)
3. Centralized Object Management (IoC)

Spring container:

creates objects
manages lifecycle
injects dependencies

👉 This is called Inversion of Control (IoC)
 */
@Component
public class JwtUtil {

    private final String SECRET = "mysecretkey";
    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

//    public String generateToken(String username, String role) {
//
//        return Jwts.builder()
//                .setSubject(username)                 // user
//                .claim("role", role)                  // role
//                .setIssuedAt(new Date())              // created time
//                .setExpiration(new Date(System.currentTimeMillis() + 3600000)) // 1 hour
//                .signWith(SignatureAlgorithm.HS256, SECRET)
//                .compact();
//    }
    public Claims validateToken(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody(); // 🔥 returns Claims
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