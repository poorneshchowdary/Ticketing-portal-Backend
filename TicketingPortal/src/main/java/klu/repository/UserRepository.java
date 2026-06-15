package klu.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import klu.model.User;

public interface UserRepository
       extends JpaRepository<User, Integer> {

    User findByEmail(String email);

    @Query("select U.role from User U where U.email=?1 and U.password=?2")
    Object validateCredentials(String email,
                               String password);
}