package com.techietact.ems.DAO;

import java.util.ArrayList;


import com.techietact.ems.Bo.Employeebo;


public interface EmployeeDAO {
	int create(Employeebo empbo);
	int update(Employeebo empbo);
	ArrayList<Employeebo> read();
	Employeebo viewById(int empid);
	int delete(int empid);
	ArrayList<Employeebo> searchByEmailId(String empEmailId);

}