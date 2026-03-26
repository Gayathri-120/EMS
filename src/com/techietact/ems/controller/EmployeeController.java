package com.techietact.ems.controller;

import java.util.Scanner;
import com.techietact.ems.controller.EmployeeController;
import com.techietact.ems.service.EmployeeService;
import com.techietact.ems.service.EmployeeServiceImpl;

	public class EmployeeController {
		public static void main(String args[]) {
			EmployeeController ec=new EmployeeController();
			EmployeeService empservice=new EmployeeServiceImpl();
			Scanner sc=new Scanner(System.in);
			ec.welcome();
			boolean status=true;
			
			while(status) {
				System.out.println();
				System.out.println("*****Employee Details using Curd Operation*****");
				System.out.println("1.Create Employee Details");
				System.out.println("2.Read Employee Details ");
				System.out.println("3.View Employee Details");
				System.out.println("4.Update Employee Details");
				System.out.println("5.Delete Employee Details");
				System.out.println("6.Search Employee Details");
				System.out.println("7.Exit");
				
				System.out.println("Enter your choice:");
				int choice=sc.nextInt();
				switch(choice) {
				case 1:	
					empservice.create();
					break;
				case 2:
					empservice.read();
					break;
				case 3:
					empservice.viewById();
					break;
				case 4:
					empservice.update();
					break;
				case 5:
					empservice.delete();
					break;
				case 6:
					empservice.searchByEmailId();
					break;
				case 7:
					System.out.println("Exit program");
					status=false;
					break;
				default:
					System.out.println("Invalid Choice!!!");
					
				
				}
			}
		}
		public void welcome() {
			System.out.println("*****WELCOME TO EMPLOYEE MANAGEMENT SYSTEM*****");
			
		}
	}