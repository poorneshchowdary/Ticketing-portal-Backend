package klu.service;

import java.util.List;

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
    
    public User login(String email,
            String password) {

	return repo.findByEmailAndPassword(
	      email,
	      password
	).orElse(null);    
    }
    
    public User getByEmail(String email) {
        return repo.findByEmail(email).orElse(null);
    }
}