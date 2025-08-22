package org.example.dto;

public class User {

  private  String usename;
    private String password;

    public User(String usename, String password) {
        this.usename = usename;
        this.password = password;
    }

    public String getUsename() {
        return usename;
    }

    public void setUsename(String usename) {
        this.usename = usename;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public User() {
    }

    @Override
    public String toString() {
        return "User{" +
                "usename='" + usename + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
