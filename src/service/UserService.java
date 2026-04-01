package service;

import java.util.ArrayList;
import java.util.List;
import model.User;

public class UserService {
	private List<User> _users = new ArrayList<>();

    public void addUser(User user) {
        _users.add(user);
    }

    public List<User> getUsers() {
        return _users;
    }
}
