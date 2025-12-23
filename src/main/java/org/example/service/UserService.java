package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dao.UserDao;
import org.example.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserDao userDao;

    public User createUser(String username) {
        return userDao.create(new User(username));
    }

    public User getUserById(Long id) {
        return userDao.findById(id).orElseThrow(() -> new RuntimeException("Пользователь не найден"));
    }

    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    public boolean updateUser(Long id, String newUsername) {
        User user = userDao.findById(id).orElse(null);
        if (user == null) {
            return false;
        }
        user.setUsername(newUsername);
        return userDao.update(user);
    }

    public boolean deleteUser(Long id) {
        return userDao.delete(id);
    }
}
