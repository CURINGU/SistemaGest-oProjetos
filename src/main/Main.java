package main;

import model.User;
import model.Project;
import model.Team;
import service.UserService;
import service.ProjectService;
import service.TeamService;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UserService userService = new UserService();
        ProjectService projectService = new ProjectService();
        TeamService teamService = new TeamService();

        int option = 0;

        while (option != 7) {

            System.out.println("\n=== MENU ===");
            System.out.println("1 - Create User");
            System.out.println("2 - List Users");
            System.out.println("3 - Create Project");
            System.out.println("4 - List Projects");
            System.out.println("5 - Create Team");
            System.out.println("6 - List Teams");
            System.out.println("7 - Exit \n");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {

                case 1:
                    createUser(scanner, userService);
                    break;

                case 2:
                    listUsers(userService);
                    break;

                case 3:
                    createProject(scanner, userService, projectService);
                    break;

                case 4:
                    listProjects(projectService);
                    break;

                case 5:
                    createTeam(scanner, userService, projectService, teamService);
                    break;

                case 6:
                    listTeams(teamService);
                    break;
            }
        }

        scanner.close();
    }

    // Cria usuário
    private static void createUser(Scanner scanner, UserService userService) {
        System.out.print("Full Name: ");
        String name = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Role (ADMIN/MANAGER/EMPLOYEE): ");
        String role = scanner.nextLine();

        System.out.print("Login: ");
        String login = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = new User(name, cpf, email, role, login, password);
        userService.addUser(user);

        System.out.println("User created!");
    }

    // Lista usuários
    private static void listUsers(UserService userService) {
        for (User u : userService.getUsers()) {
            System.out.println(u.getFullName() + " - " + u.getRole());
        }
    }

    // Cria projeto
    private static void createProject(Scanner scanner, UserService userService, ProjectService projectService) {

        System.out.print("Project Name: ");
        String name = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        System.out.print("Status: ");
        String status = scanner.nextLine();

        // Seleciona gerente
        System.out.println("Select Manager:");
        List<User> users = userService.getUsers();

        for (int i = 0; i < users.size(); i++) {
            System.out.println(i + " - " + users.get(i).getFullName());
        }

        int index = scanner.nextInt();
        scanner.nextLine();

        User manager = users.get(index);

        Project project = new Project(
                name,
                description,
                new Date(),
                new Date(),
                status,
                manager
        );

        projectService.addProject(project);

        System.out.println("Project created!");
    }

    // Lista projetos
    private static void listProjects(ProjectService projectService) {
        for (Project p : projectService.getProjects()) {
            System.out.println(p.getName());
            System.out.println("Manager: " + p.getManager().getFullName());
        }
    }

 // Cria equipe
    private static void createTeam(Scanner scanner, UserService userService, ProjectService projectService, TeamService teamService) {

        System.out.print("Team Name: ");
        String name = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        Team team = new Team(name, description, new ArrayList<>(), new ArrayList<>());

        // Adiciona membros
        List<User> users = userService.getUsers();

        System.out.println("Add members (type index, -1 to stop):");

        for (int i = 0; i < users.size(); i++) {
            System.out.println(i + " - " + users.get(i).getFullName());
        }

        int index = scanner.nextInt();

        while (index != -1) {
            team.addMember(users.get(index));
            index = scanner.nextInt();
        }

        scanner.nextLine();

        // Adiciona projetos
        List<Project> projects = projectService.getProjects();

        System.out.println("Add projects (type index, -1 to stop):");

        for (int i = 0; i < projects.size(); i++) {
            System.out.println(i + " - " + projects.get(i).getName());
        }

        int pIndex = scanner.nextInt();

        while (pIndex != -1) {
            team.addProject(projects.get(pIndex));
            pIndex = scanner.nextInt();
        }

        scanner.nextLine();

        teamService.addTeam(team);

        System.out.println("Team created!");
    }

    // Lista equipes
    private static void listTeams(TeamService teamService) {
        for (Team t : teamService.getTeams()) {

            System.out.println("Team: " + t.getName());
            System.out.println("Members:");

            for (User u : t.getMembers()) {
                System.out.println("- " + u.getFullName());
            }
            
            System.out.println("Projects:");
            for (Project p : t.getProjects()) {
                System.out.println("- " + p.getName());
            }
        }
    }
}