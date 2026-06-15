package klu.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import klu.model.User;
import klu.service.JwtService;
import klu.service.UserService;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    UserService service;

    @Autowired
    JwtService JWT;

    // =====================================================
    // GET ALL USERS
    // =====================================================

    @GetMapping
    public List<User> getAllUsers(
            @RequestHeader("Token") String token)
            throws Exception {

        JWT.validateJWT(token);

        return service.getAllUsers();
    }

    // =====================================================
    // CREATE USER / SIGNUP
    // =====================================================

    @PostMapping
    public User createUser(
            @RequestBody User user) {

        return service.createUser(user);
    }

    // =====================================================
    // LOGIN
    // =====================================================

    @PostMapping("/login")
    public Object login(
            @RequestBody User user) {

        return service.login(
                user.getEmail(),
                user.getPassword()
        );
    }

    // =====================================================
    // PROFILE
    // =====================================================

    @GetMapping("/profile")
    public Object profile(
            @RequestHeader("Token") String token)
            throws Exception {

        return JWT.validateJWT(token);
    }

    // =====================================================
    // USER INFO
    // =====================================================

    @GetMapping("/uinfo")
    public Object uinfo(
            @RequestHeader("Token") String token)
            throws Exception {

        return JWT.validateJWT(token);
    }

    // =====================================================
    // GET USER BY ID
    // =====================================================

    @GetMapping("/{id}")
    public User getUserById(
            @PathVariable Integer id,
            @RequestHeader("Token") String token)
            throws Exception {

        JWT.validateJWT(token);

        return service.getUserById(id);
    }

    // =====================================================
    // UPDATE USER
    // =====================================================

    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable Integer id,
            @RequestBody User user,
            @RequestHeader("Token") String token)
            throws Exception {

        JWT.validateJWT(token);

        return service.updateUser(id, user);
    }

    // =====================================================
    // DELETE USER
    // =====================================================

    @DeleteMapping("/{id}")
    public String deleteUser(
            @PathVariable Integer id,
            @RequestHeader("Token") String token)
            throws Exception {

        JWT.validateJWT(token);

        service.deleteUser(id);

        return "User Deleted Successfully";
    }
}