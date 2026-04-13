package com.globalconnectchats;

import java.util.HashMap;
import java.util.Map;

public class UserDatabase {
    private static UserDatabase instance;
    private final Map<String, User> users = new HashMap<>();
    private UserDatabase() {}
    public static UserDatabase getInstance() {
        if (instance == null) instance = new UserDatabase();
        return instance;
    }
    public boolean addUser(User u) {
        if (users.containsKey(u.getUsername())) return false;
        users.put(u.getUsername(), u);
        return true;
    }
    public User findUserByUsername(String username) { return users.get(username); }
}