package com.techietact.ems.service;

public interface EmployeeService {
	void create();
	void read();
	void viewById();
	void update();
	void delete();
	void searchByEmailId();
	void login(String EmailId,String password);

}
