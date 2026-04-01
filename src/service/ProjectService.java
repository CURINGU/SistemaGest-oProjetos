package service;

import java.util.ArrayList;
import java.util.List;
import model.Project;

public class ProjectService {
	private List<Project> _projects = new ArrayList<>();

    public void addProject(Project project) {
        _projects.add(project);
    }

    public List<Project> getProjects() {
        return _projects;
    }
}
