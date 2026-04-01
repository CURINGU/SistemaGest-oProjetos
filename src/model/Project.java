package model;

import java.util.Date;

public class Project {
	private String _name;
    private String _description;
    private Date _startDate;
    private Date _endDate;
    private String _status;
    private User _manager;

    public Project(String name, String description, Date startDate, Date endDate, String status, User manager) {
        this._name = name;
        this._description = description;
        this._startDate = startDate;
        this._endDate = endDate;
        this._status = status;
        this._manager = manager;
    }

    public String getName() {
        return _name;
    }
    
    public User getManager()
    {
    	return _manager;
    }
}
