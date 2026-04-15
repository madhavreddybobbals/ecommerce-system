package com.ecommerce.gateway.security;

import io.jsonwebtoken.Claims;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component // Registers this class as a Spring bean so Gateway can auto-detect and apply it
public class JwtFilter implements GlobalFilter {

    private final JwtUtil jwtUtil;

    // Constructor Injection (recommended) → Spring injects JwtUtil automatically
    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        // 1. Get request path (used for route-based authorization decisions)
        String path = exchange.getRequest().getURI().getPath();

        // 2. Allow public endpoints (login/register should not require token)
        if (path.contains("/auth")) {
            return chain.filter(exchange);
        }

        // 3. Extract Authorization header
        String header = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        // 4. Validate header presence and format: "Bearer <token>"
        if (header == null || !header.startsWith("Bearer ")) {
            return onError(exchange, "Missing or invalid Authorization header");
        }

        // 5. Extract JWT token (remove "Bearer ")
        String token = header.substring(7);

        try {
            // 6. Parse and validate token (signature, expiry, etc.)
            Claims claims = jwtUtil.validateToken(token);

            // 7. Extract user info from token
            String username = claims.getSubject(); // standard JWT field
            String role = claims.get("role", String.class); // custom claim

            // 8. 🔐 Role-Based Authorization
            // Example: Only ADMIN can access /products APIs
            if (path.contains("/products") && !"ADMIN".equals(role)) {
                return onError(exchange, "Access denied: ADMIN only");
            }
            if (path.startsWith("/orders") && !"USER".equals(role)) {
                throw new RuntimeException("Only USER can place orders");
            }

            // 9. Pass user details to downstream services via headers
            // (so microservices don't need to decode JWT again)
            ServerWebExchange modifiedExchange = exchange.mutate()
                    .request(builder -> builder
                            .header("X-User-Name", username)
                            .header("X-User-Role", role)
                    )
                    .build();

            // 10. Continue filter chain → request goes to actual microservice
            return chain.filter(modifiedExchange);

        } catch (Exception e) {
            // 11. Any token parsing/validation error → Unauthorized
            return onError(exchange, "Invalid or expired token");
        }
    }

    // Utility method to return proper HTTP response instead of throwing exception
    private Mono<Void> onError(ServerWebExchange exchange, String message) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        // Optional: you can also write response body here
        return exchange.getResponse().setComplete();
    }
}
/*
What each important part does
@Component

Registers filter so Spring Gateway automatically applies it to every request

GlobalFilter

Runs for every incoming request → central place for auth

Path check
if (path.contains("/auth"))

Login/register endpoints must be public → skip JWT validation

Authorization header validation
Authorization: Bearer <token>

Ensures request is authenticated

Token validation
Claims claims = jwtUtil.validateToken(token);
verifies signature
checks expiry
extracts payload
Role extraction
String role = claims.get("role", String.class);

JWT contains:

{
  "sub": "madhav",
  "role": "ADMIN"
}
Role-based access control
if (path.contains("/products") && !"ADMIN".equals(role))

Meaning:

/products APIs → restricted
only ADMIN allowed
Passing user data downstream
.header("X-User-Name", username)
.header("X-User-Role", role)

Now your microservices can access:

request.getHeader("X-User-Name");

👉 No need to decode JWT again → better performance

Error handling
return onError(exchange, "Invalid token");

Returns:

401 Unauthorized

Instead of crashing app

🔥 Why this design is used (important)
Feature	Benefit
Gateway Filter	Central security
JWT Validation	Stateless auth
Role Check	Authorization
Headers forwarding	Microservices simplicity
 */