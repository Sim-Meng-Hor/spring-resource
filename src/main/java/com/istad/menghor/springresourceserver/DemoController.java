package com.istad.menghor.springresourceserver;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoController {
    @GetMapping("/public")
    public Map<String, Object> getPublicApi() {
        return Map.of("message", "Hello World!");
    }

    @GetMapping("/private")
    public Map<String, Object> getPrivateApi() {
        return Map.of("message", "Private Key");
    }
}
