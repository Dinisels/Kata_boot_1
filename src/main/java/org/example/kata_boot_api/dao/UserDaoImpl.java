package org.example.kata_boot_api.dao;


import org.example.kata_boot_api.model.User;
import org.springframework.stereotype.Repository;

import jakarta.persistence.*;
import java.util.List;
import java.util.Optional;

@Repository
public class UserDaoImpl implements UserDAO {

    @PersistenceContext
    private EntityManager entityManager;

    public UserDaoImpl() {}

    @Override
    public List<User> getAllUsers() {
        return entityManager.createQuery("select u from User u", User.class).getResultList();
    }

    @Override
    public void createUser(User user) {
        entityManager.persist(user);
    }

    @Override
    public void updateUser(User user) {
        entityManager.merge(user);
    }

    @Override
    public Optional<User> getUserById(int userId) {
        User user = entityManager.find(User.class, userId);
        return Optional.ofNullable(user);
    }

    @Override
    public void deleteUser(User user) {
        entityManager.remove(user);
    }
}
