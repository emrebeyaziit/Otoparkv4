package model;

public class AdminUser {
    private String username;
    private String password;

    public AdminUser(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean checkCredentials(String user, String pass) {
        return this.username.equals(user) && this.password.equals(pass);
    }
}