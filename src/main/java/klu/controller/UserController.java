package klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import klu.jwt.JwtUtil;
import klu.model.LoginRequest;
import klu.model.LoginResponse;
import klu.model.User;
import klu.service.UserService;


@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService service;

    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return service.createUser(user);
    }
    
    @PostMapping("/login")
    public Object login(@RequestBody LoginRequest request) {

        User user = service.login(
                request.getEmail(),
                request.getPassword()
        );

        if(user == null) {
            return "Invalid Credentials";
        }

        String token =
                JwtUtil.generateToken(
                        user.getEmail()
                );

        return new LoginResponse(
                token,
                user.getRole(),
                user.getEmail(),
                user.getName()
        );
    }
    
    @GetMapping("/profile")
    public Object profile(
            @RequestHeader("token") String token) {

        String email = JwtUtil.getEmail(token);

        return service.getByEmail(email);
    }
    
    
}