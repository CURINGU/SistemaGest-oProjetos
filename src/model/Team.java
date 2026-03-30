package model;

import java.util.List;

public class Team {
	private String _name;
    private String _description;
    private List<User> _members;

    public Team(String name, String description, List<User> members) {
        this._name = name;
        this._description = description;
        this._members = members;
    }

    public void addMember(User user) {
        _members.add(user);
    }
}
