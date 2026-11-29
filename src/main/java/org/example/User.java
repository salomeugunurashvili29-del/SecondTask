package org.example;

public class User {
    private String username;
    private String password;
    private int age;

    // Setter მეთოდები
    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // მომხმარებლის შემოწმება
    public void validateUser() {

        if (!username.isEmpty() && password.length() >= 8 && age >= 18) {
            System.out.println("User validation passed");
        } else {
            System.out.println("User validation failed");
        }
    }

}
