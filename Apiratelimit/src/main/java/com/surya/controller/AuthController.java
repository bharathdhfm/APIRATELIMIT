package com.surya.controller;

import com.surya.model.User;
import com.surya.service.AuthService;
import com.surya.service.RateLimiterService;
import java.util.HashMap;
import java.util.Map;
import org.springframework.data.redis.core.StringRedisTemplate;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @Autowired
    private RateLimiterService rateLimiterService;

    // ✅ Register
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    // ✅ Login
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return service.login(user.getUsername(), user.getPassword());
    }

    // ✅ Protected API
    @GetMapping("/data")
    public ResponseEntity<String> getData(HttpServletRequest request) {

        String username = (String) request.getAttribute("user");

        // 🔥 IP capture
        String ip = request.getRemoteAddr();
        if (ip.equals("0:0:0:0:0:0:0:1")) {
            ip = "127.0.0.1";
        }

        User user = service.getUser(username);

        // 🔥 pass combined key
        boolean allowed = rateLimiterService.isAllowed(username + ":" + ip, user.getRole());

        if (!allowed) {
            return ResponseEntity.status(429)
                    .header("Retry-After", "60")
                    .body("Too Many Requests ❌");
        }

        return ResponseEntity.ok("Success ✅");
    }
    @Autowired
    private StringRedisTemplate redisTemplate;

    @GetMapping("/stats")
    public Map<String, Object> getStats(HttpServletRequest request) {

        String username = (String) request.getAttribute("user");

        String ip = request.getRemoteAddr();

        // optional IPv6 fix
        if (ip.equals("0:0:0:0:0:0:0:1")) {
            ip = "127.0.0.1";
        }

        String key = "rate:" + username + ":" + ip;

        Long count = redisTemplate.opsForZSet().zCard(key);

        Map<String, Object> response = new HashMap<>();
        response.put("user", username);
        response.put("requests", count == null ? 0 : count);
        response.put("limit", 5);

        return response;
    }
}