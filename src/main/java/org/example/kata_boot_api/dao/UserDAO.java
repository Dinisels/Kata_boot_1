package org.example.kata_boot_api.dao;



import org.example.kata_boot_api.model.User;

import java.util.List;
import java.util.Optional;

public interface UserDAO {
    List<User> getAllUsers();
    void createUser(User user);
    void updateUser(User user);
    Optional<User> getUserById(int userId);
    void deleteUser(User user);
}