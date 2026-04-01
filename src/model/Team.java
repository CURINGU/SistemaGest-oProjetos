package model;

import java.util.List;

public class Team {
	private String _name;
    private String _description;
    private List<User> _members;
    private List<Project> _projects;

    public Team(String name, String description, List<User> members, List<Project> projects) {
        this._name = name;
        this._description = description;
        this._members = members;
        this._projects = projects;
    }

    public void addMember(User user) {
        _members.add(user);
    }
    
    public void addProject(Project project) {
        _projects.add(project);
    }
    
    public String getName() {
    	return _name;
    }
    
    public List<User> getMembers()
    {
    	return _members;
    }
    
    public List<Project> getProjects() {
        return _projects;
    }
}
