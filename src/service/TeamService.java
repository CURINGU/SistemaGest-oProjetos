package service;

import java.util.ArrayList;
import java.util.List;
import model.Team;

public class TeamService {
	private List<Team> _teams = new ArrayList<>();

    public void addTeam(Team team) {
        _teams.add(team);
    }

    public List<Team> getTeams() {
        return _teams;
    }
}
