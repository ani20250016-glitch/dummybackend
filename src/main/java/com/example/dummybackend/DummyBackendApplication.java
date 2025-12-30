package com.example.dummybackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class DummyBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(DummyBackendApplication.class, args);
    }
}

@RestController
class HealthController {

    @GetMapping("/")
    public String home() {
        return "Dummy Backend is running";
    }

    @GetMapping("/api/health")
    public String health() {
        return "OK";
    }
}
