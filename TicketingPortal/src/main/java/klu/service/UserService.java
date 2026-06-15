package klu.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import klu.model.User;
import klu.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    public List<User> getAllUsers() {

        return repo.findAll();
    }

    public User createUser(User user) {

        return repo.save(user);
    }

    // LOGIN

    @Autowired
    JwtService JWT;

    public Object login(String email,
                        String password) {

        Map<String, Object> response =
                new HashMap<>();

        try {

            Object role =
                    repo.validateCredentials(
                            email,
                            password
                    );

            if(role != null) {

                response.put("code", 200);

                response.put(
                        "jwt",
                        JWT.generateJWT(email, role)
                );

            }
            else {

                response.put("code", 404);
                response.put("message",
                        "Invalid Credentials");
            }

        } catch(Exception e) {

            response.put("code", 500);
            response.put("message",
                    e.getMessage());
        }

        return response;
    }
    public User getUserById(Integer id) {

        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));
    }
    public User updateUser(Integer id,User user) {

		User existing =repo.findById(id).orElseThrow(() ->new RuntimeException("User Not Found"));
		
		existing.setName(user.getName());
		existing.setEmail(user.getEmail());
		existing.setPassword(user.getPassword());
		existing.setRole(user.getRole());
		existing.setStatus(user.getStatus());
		
		return repo.save(existing);
	}
    public void deleteUser(Integer id) {

        User user =
                repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        repo.delete(user);
    }
}