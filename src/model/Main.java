package model;

import model.User;

public class Main {
	public static void main(String[] args) {

        User admin = new User(
            "John Doe",
            "12345678900",
            "john@email.com",
            "ADMIN",
            "john",
            "123"
        );

        System.out.println(admin.getFullName() + "\n" + admin.getRole() + "\n" + admin.getCpf() + "\n" + admin.getEmail() + "\n"
        		+ admin.getLogin() + "\n" + admin.getPassword());
    }
}
