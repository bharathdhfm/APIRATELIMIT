package com.surya.controller;

import com.surya.exception.RateLimitException;
import com.surya.service.RateLimiterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @Autowired
    private RateLimiterService rateLimiterService;

    @GetMapping("/data")
    public String getData(@RequestHeader("user") String userId) {

        if (!rateLimiterService.isAllowed(userId)) {
        	throw new RateLimitException("Too Many Requests ❌");
        }

        return "Request Success ✅";
    }
}