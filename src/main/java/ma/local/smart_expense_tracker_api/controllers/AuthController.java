package ma.local.smart_expense_tracker_api.controllers;

import jakarta.validation.Valid;
import ma.local.smart_expense_tracker_api.dtos.UserRegistrationDto;
import ma.local.smart_expense_tracker_api.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody UserRegistrationDto registrationDto) {
        userService.registerUser(registrationDto);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User registered successfully");
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(Authentication authentication) {
        // If the user reaches here, Spring Security Basic Auth already authenticated them
        Map<String, String> response = new HashMap<>();
        response.put("message", "Logged in successfully");
        response.put("username", authentication.getName());
        return ResponseEntity.ok(response);
    }
}
