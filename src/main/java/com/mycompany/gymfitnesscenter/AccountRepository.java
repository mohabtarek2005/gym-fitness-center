package com.mycompany.gymfitnesscenter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Process-local account storage shared by the Swing screens.
 */
public final class AccountRepository {
    private static final AccountRepository INSTANCE = new AccountRepository();

    private final List<User> users = new ArrayList<>();
    private final List<Trainer> trainers = new ArrayList<>();
    private final List<Admin> admins = new ArrayList<>();

    private AccountRepository() {
        users.add(new User("mo", 111, "mo@gmail.com", "1234"));
        trainers.add(new Trainer("trainer", 201, "trainer123"));
        admins.add(new Admin("admin", 301, "admin@example.com", "admin123"));
    }

    public static AccountRepository getInstance() {
        return INSTANCE;
    }

    public List<User> getUsers() {
        return Collections.unmodifiableList(users);
    }

    public List<Trainer> getTrainers() {
        return Collections.unmodifiableList(trainers);
    }

    public List<Admin> getAdmins() {
        return Collections.unmodifiableList(admins);
    }

    public void addUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User is required.");
        }
        boolean duplicateId = users.stream().anyMatch(existing -> existing.getID() == user.getID());
        boolean duplicateEmail = users.stream()
                .anyMatch(existing -> existing.getEmail().equalsIgnoreCase(user.getEmail()));
        if (duplicateId) {
            throw new IllegalArgumentException("That user ID is already registered.");
        }
        if (duplicateEmail) {
            throw new IllegalArgumentException("That email address is already registered.");
        }
        users.add(user);
    }
}
