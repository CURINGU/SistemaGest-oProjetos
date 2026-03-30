package model;

public class User {
	private String _fullName;
    private String _cpf;
    private String _email;
    private String _role;
    private String _login;
    private String _password;

    public User(String fullName, String cpf, String email, String role, String login, String password) {
        this._fullName = fullName;
        this._cpf = cpf;
        this._email = email;
        this._role = role;
        this._login = login;
        this._password = password;
    }

    public String getFullName() {
        return _fullName;
    }
    
    public String getRole() {
        return _role;
    }
    
    public String getCpf()
    {
    	return _cpf;
    }
    
    public String getEmail()
    {
    	return _email;
    }
    
    public String getLogin()
    {
    	return _login;
    }
    
    public String getPassword()
    {
    	return _password;
    }
}
