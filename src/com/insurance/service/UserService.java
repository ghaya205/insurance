package com.insurance.service;

import com.insurance.dao.FileDao;
import com.insurance.entity.Role;
import com.insurance.entity.User;

import java.util.List;
import java.util.Optional;

public class UserService {

    private final FileDao<User> dao = new FileDao<>("data/users.dat");
    private long nextId = 1;

    public UserService() {
        // Ensure default admin exists
        List<User> users = dao.loadAll();
        if (users.isEmpty()) {
            User admin = new User(nextId++, "Admin", "admin@insurance.com", "0000", Role.ADMIN);
            users.add(admin);
            dao.saveAll(users);
        } else {
            nextId = users.stream().mapToLong(User::getId).max().orElse(0) + 1;
        }
    }

    public List<User> getAllUsers() {
        return dao.loadAll();
    }

    public Optional<User> findByEmail(String email) {
        return dao.loadAll().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public Optional<User> findById(long id) {
        return dao.loadAll().stream().filter(u -> u.getId() == id).findFirst();
    }

    /** Returns null on success, error message on failure. */
    public String register(String username, String email, String password, Role role) {
        if (findByEmail(email).isPresent()) return "Email already exists.";
        List<User> users = dao.loadAll();
        User u = new User(nextId++, username, email, password, role);
        users.add(u);
        dao.saveAll(users);
        return null;
    }

    /** Returns the logged-in user or null. */
    public User login(String email, String password) {
        return findByEmail(email)
                .filter(u -> u.getPassword().equals(password))
                .orElse(null);
    }

    public boolean updateUser(User updated) {
        List<User> users = dao.loadAll();
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == updated.getId()) {
                users.set(i, updated);
                dao.saveAll(users);
                return true;
            }
        }
        return false;
    }

    public boolean deleteUser(long id) {
        List<User> users = dao.loadAll();
        boolean removed = users.removeIf(u -> u.getId() == id);
        if (removed) dao.saveAll(users);
        return removed;
    }
}
