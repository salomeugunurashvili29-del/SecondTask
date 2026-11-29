package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // პირველი მომხმარებელი
        User user1 = new User();

        user1.setUsername("Salome");
        user1.setPassword("12345678");
        user1.setAge(45);

        user1.validateUser();


        // მეორე მომხმარებელი
        User user2 = new User();

        user2.setUsername("salome");
        user2.setPassword("1234");
        user2.setAge(10);

        user2.validateUser();
    }


}
