package org.example.kata_boot_api.services;



import org.example.kata_boot_api.model.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    void createUser(User user);
    void updateUser(User user);
    User getUserById(int userId);
    void deleteUser(int userId);
}
