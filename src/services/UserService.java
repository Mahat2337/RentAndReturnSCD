package services;

import models.User;
import java.io.*;
import java.util.ArrayList;

public class UserService {
    private ArrayList<User> users;
    private final String FILE = "users.dat";

    public UserService() {
        load();
        if (users.isEmpty()) {
            users.add(new User("Admin", "admin", "admin", true));
            save();
        }
    }

    public void signup(String name, String email, String password) {
        users.add(new User(name, email, password, false));
        save();
    }

    public User login(String email, String pass) {
        for (User u : users) {
            if (u.getEmail().equals(email) && u.checkPassword(pass))
                return u;
        }
        return null;
    }

    private void save() {
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(FILE))) {
            o.writeObject(users);
        } catch (Exception ignored) {}
    }

    private void load() {
        try (ObjectInputStream i = new ObjectInputStream(new FileInputStream(FILE))) {
            users = (ArrayList<User>) i.readObject();
        } catch (Exception e) {
            users = new ArrayList<>();
        }
    }
}
