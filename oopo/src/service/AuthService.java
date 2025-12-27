package service;

import model.AdminUser;
import exception.AuthenticationException;

public class AuthService {
    // Default password is set here
    private AdminUser admin = new AdminUser("admin", "12345");

    public void login(String username, String password) throws AuthenticationException {
        if (!admin.checkCredentials(username, password)) {
            throw new AuthenticationException("Invalid username or password!");
        }
        System.out.println("Login successful. Welcome Admin.");
    }
}