package com.bookplatform.bookplatform.controller;
import com.bookplatform.bookplatform.dto.LoginRequest;
import com.bookplatform.bookplatform.dto.UserRequest;
import com.bookplatform.bookplatform.dto.ProfileRequest;
import com.bookplatform.bookplatform.entity.User;
import com.bookplatform.bookplatform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bookplatform.bookplatform.dto.AuthResponse;
import org.springframework.security.core.Authentication;
@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody UserRequest request) {
        System.out.println("REGISTER ENDPOINT HIT");

        User user = new User();
        user.setUsername(request.username);
        user.setEmail(request.email);
        user.setPassword(request.password);
        user.setProfilePicture(request.profilePicture);

        return userService.registerUser(user);
    }
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        String token = userService.login(
                request.email,
                request.password
        );

        return new AuthResponse(token);
    }
    @GetMapping("/profile")
    public User getProfile(
            Authentication authentication
    ) {

        System.out.println(
            "AUTH = "
            + authentication
        );

        System.out.println(
            "EMAIL = "
            + authentication.getName()
        );

        return userService.getProfile(
                authentication.getName()
        );
    }
    @PutMapping("/profile")
    public User updateProfile(
            @RequestBody ProfileRequest request,
            Authentication authentication
    ) {

        return userService.updateProfile(
                authentication.getName(),
                request
        );
    }
}
