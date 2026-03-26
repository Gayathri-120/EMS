package com.techietact.ems.service;

import java.util.ArrayList;
import java.util.Scanner;

import com.techietact.ems.Bo.Employeebo;
import com.techietact.ems.DAO.EmployeeDAO;
import com.techietact.ems.DAO.EmployeeDAOImpl;

public class EmployeeServiceImpl implements EmployeeService {
	EmployeeDAO empDAO=new EmployeeDAOImpl();
	ArrayList<Employeebo> emplist=new ArrayList<>();

	@Override
	public void create() {
		Employeebo empbo=new Employeebo();
		Scanner sc=new Scanner(System.in);
		//empbo.setEmployeeId(employeeIdCount++);
		
		System.out.println("Enter Employee name is:");
		boolean empNameStatus=true;
		try {
			while(empNameStatus) {
				String empName=sc.nextLine().toUpperCase();
				if(!empName.isEmpty() && empName.length() <= 50) {
					empbo.setEmployee_Name(empName);
					empNameStatus=false;
				}else {
					System.out.println("Invalid name. spaces allowed(Max 50  characters).");
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
     System.out.println("Enter Email id is:");
 		
 		boolean empEmail=true;
 		try {
 			while(empEmail) {
 				String EmailId=sc.nextLine();
 				if(!EmailId.isEmpty()&& EmailId.matches("^[a-z0-9._]+@gmail.com$")) {
 					empbo.setEmail_Id(EmailId);
 					empEmail=false;
 				}else {
 					System.out.println("Invalid email! Please enter a valid Gmail address (e.g. yourname123@gmail.com).:");
 				}
 			}
 		}catch(Exception e) {
 			e.printStackTrace();
 		}
 		System.out.println("Enter password is:");
		boolean emppasswordStatus=true;
		try {
			while(emppasswordStatus) {
				String emppassword=sc.nextLine().toLowerCase();
				if(!emppassword.isEmpty() && emppassword.length() <= 15) {
					empbo.setPassword(emppassword);
					emppasswordStatus=false;
				}else {
					System.out.println(" Invalid password. spaces allowed (Max 15 characters).");
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
 		System.out.println("Enter Mobile Number:");
		boolean empMobNo=true;
		try {
			while(empMobNo) {
					String mobileNumber=sc.nextLine();
					if(!mobileNumber.isEmpty()&& mobileNumber.matches("[6-9]\\d{9}$")) {
						empbo.setMobile_No(mobileNumber);
						empMobNo = false;
					}else {
						System.out.println("Invalid format! Please enter a 10-digit mobile number starting with 6, 7, 8, or 9.(ex:9876543210):");
					}
			}
				
				} catch (Exception e) {
					e.printStackTrace();
					
				}
		System.out.println("Enter the Date of birth is(DD/MM/YYYY):");
		 boolean validDob = false;
        while (!validDob) {
		 
	     String Dob = sc.nextLine();
	     try {
         
	    	 if(!Dob.isEmpty()&& Dob.matches("\\d{2}/\\d{2}/\\d{4}$")) {
            empbo.setDateof_birth(Dob);
            validDob = true;
	    	 }
         else{
            System.out.println("Invalid date format. Please use DD/MM/YYYY.");
        }
	     }
        catch (Exception e) {
       	 e.printStackTrace();
        }
    }
		System.out.println("Enter address is:");
		boolean empAddressStatus=true;
		try {
			while(empAddressStatus) {
				String empAddr=sc.nextLine().toUpperCase();
				if(!empAddr.isEmpty() && empAddr.length() <= 100) {
					empbo.setAddress(empAddr);
					empAddressStatus=false;
				}else {
					System.out.println(" Invalid address. spaces allowed (Max 50 characters).");
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("Enter city is:");
		boolean empCityStatus=true;
		try {
			while(empCityStatus) {
				String empcity=sc.nextLine().toUpperCase();
				if(!empcity.isEmpty() && empcity.length() <= 50) {
					empbo.setCity(empcity);
					empCityStatus=false;
				}else {
					System.out.println(" Invalid city . spaces allowed (Max 50 characters).");
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("Enter State is:");
		boolean empStateStatus=true;
		try {
			while(empStateStatus) {
				String empState=sc.nextLine().toUpperCase();
				if(!empState.isEmpty() && empState.length() <= 50) {
					empbo.setState(empState);
					empStateStatus=false;
				}else {
					System.out.println(" Invalid State . spaces allowed (Max 50 characters).");
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("Enter Country is:");
		boolean empCountryStatus=true;
		try {
			while(empCountryStatus) {
				String empCountry=sc.nextLine().toUpperCase();
				if(!empCountry.isEmpty() && empCountry.length() <= 50) {
					empbo.setCountry(empCountry);
					empCountryStatus=false;
				}else {
					System.out.println(" Invalid country. spaces allowed (Max 50 characters).");
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		int status=empDAO.create(empbo);
		//emplist.add(empbo);
		System.out.println("*****Employee Details Created Successfully*****");
		
		
		login(empbo.getEmail_Id(),empbo.getPassword());
			
		
	}
	

	@Override
	public void login(String EmailId, String password) {
		Employeebo empbo=new Employeebo();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the login details");
		//sc.nextLine();
		boolean login =  true;
		while(login) {
		
			System.out.println("Enter the username(Emailid):");	
			String currentusername = sc.nextLine();
			
			System.out.println("Enter the password:");
			String currentpassword = sc.nextLine();
			
			if(!currentusername.isEmpty()&&!currentpassword.isEmpty()) {
				if(currentusername.equals(EmailId)&&currentpassword.equals(password)) {
					System.out.println("Login successfully!!!! ");
					login = false;
				}else {
					System.out.println("Incorrect username or password");

					
				}
			}
		}
		
	}
	
	
		
	@Override
	public void read() {
		ArrayList<Employeebo> emplist= empDAO.read();
		System.out.println("Read Employee Details");
    	
    	if(emplist.isEmpty() ) {
    		System.out.println("No Record Found...");
    	}
    	else {
    		for(Employeebo employeebo:emplist) {
    	
    		System.out.println("Employee Id is:"+employeebo.getEmployee_Id());
    		System.out.println("Employee Name is:"+employeebo.getEmployee_Name());
    		System.out.println("Employee Email Id is:"+employeebo.getEmail_Id());
    		System.out.println("Employee password is:"+employeebo.getPassword());
    		System.out.println("Employee Mobile Number is:"+employeebo.getMobile_No());
    		System.out.println("Employee Date of birth is(DD/MM/YYYY):"+employeebo.getDateof_birth());
    		System.out.println("Employee Address is:"+employeebo.getAddress());
    		System.out.println("Employee city is:"+employeebo.getCity());
    		System.out.println("Employee state is:"+employeebo.getState());
    		System.out.println("Employee country is:"+employeebo.getCountry());
    		System.out.println();

    		
    		}
    		System.out.println("*****Read operation completed*****");
    		
    	}
		
		
	}

	@Override
	public void viewById() {
		System.out.println("****View Employee Details Using Id****");
		 Scanner sc=new Scanner(System.in);
		 Employeebo empbo=new Employeebo();
		 System.out.println("Enter employee id is:");
		 int empid=sc.nextInt();
		 sc.nextLine();
		 if (0 < empid) {
				empbo =empDAO.viewById(empid);
		 if(null!=empbo) {
			 if(empbo.getEmployee_Id()==empid) {
				 System.out.println("Employee Id is:"+empbo.getEmployee_Id());
		    		System.out.println("Employee Name is:"+empbo.getEmployee_Name());
		    		System.out.println("Employee Email Id is:"+empbo.getEmail_Id());
		    		System.out.println("Employee password is:"+empbo.getPassword());
		    		System.out.println("Employee Mobile Number is:"+empbo.getMobile_No());
		    		System.out.println("Employee Date of birth is(DD/MM/YYYY):"+empbo.getDateof_birth());
		    		System.out.println("Employee Address is:"+empbo.getAddress());
		    		System.out.println("Employee city is:"+empbo.getCity());
		    		System.out.println("Employee state is:"+empbo.getState());
		    		System.out.println("Employee country is:"+empbo.getCountry());
		    		System.out.println();
		    		System.out.println("*****View Operation Completed*****");
				 
				   
			 }
			 else {
				 System.out.println("Not View Employee id is incorrect");
			 }
		 }
		 
		 }
		
		
	}

	@Override
	public void update() {
		//Employeebo empbo=new Employeebo();
		Scanner sc=new Scanner(System.in);
		System.out.println("*****Start Updating Employee Details*****");
//		int empid=0;
		System.out.println("Enter Employee id is:");
		int empid=sc.nextInt();
		//sc.nextLine();
		boolean record=false;
		ArrayList<Employeebo> emplist=empDAO.read();
		for(Employeebo eb:emplist) {
			if(empid==eb.getEmployee_Id()) {
				record=true;
				
				boolean found=true;
				while(found) {
					System.out.println("which field do you want to update?");
					System.out.println("1. Employee name");
					System.out.println("2.Employee email id");
					System.out.println("3.Employee password ");
					System.out.println("4.Employee mobile numer");
					System.out.println("5.Employee date of birth");
					System.out.println("6.Employee Address");
					System.out.println("7.Employee city");
					System.out.println("8.Employee state");
					System.out.println("9.Employee country");
					System.out.println("10.Exit");
					System.out.println("Enter your choice:");
					int choice=sc.nextInt();
					sc.nextLine();
					switch(choice) {
					case 1:
						
						 System.out.println("Enter Employee  name is:");
							boolean empNameStatus=true;
							try {
								while(empNameStatus) {
									String empName=sc.nextLine().toUpperCase();
									if(!empName.isEmpty() && empName.length() <= 50) {
										eb.setEmployee_Name(empName);;
										empNameStatus=false;
									}else {
										System.out.println("Invalid name. spaces allowed (Max 50 characters).");
									}
								}
							}catch(Exception e) {
								e.printStackTrace();
							}
							System.out.println("*****Employee Name Update Successfully*****");
							break;
					case 2:
						System.out.println("Enter Student Email Address:");
				 		
				 		boolean empEmail=true;
				 		try {
				 			while(empEmail) {
				 				String EmailId=sc.nextLine();
				 				if(!EmailId.isEmpty()&& EmailId.matches("^[a-z0-9._]+@gmail.com$")) {
				 					eb.setEmail_Id(EmailId);
				 					empEmail=false;
				 				}else {
				 					System.out.println("Invalid email! Please enter a valid Gmail address (e.g. yourname123@gmail.com).:");
				 				}
				 			}
				 		}catch(Exception e) {
				 			e.printStackTrace();
				 		}
				 		System.out.println("*****Employee Email Id Update Successfully*****");
				 		break;
					case 3:
						System.out.println("Enter password is:");
						boolean emppasswordStatus=true;
						try {
							while(emppasswordStatus) {
								String emppassword=sc.nextLine().toLowerCase();
								if(!emppassword.isEmpty() && emppassword.length() <= 50) {
									eb.setPassword(emppassword);
									emppasswordStatus=false;
								}else {
									System.out.println(" Invalid password. spaces allowed (Max 50 characters).");
								}
							}
						}catch(Exception e) {
							e.printStackTrace();
						}
						System.out.println("*****Employee Email Password Update Successfully*****");
						break;
					case 4:
						System.out.println("Enter Mobile Number:");
						boolean empMobNo=true;
						try {
							while(empMobNo) {
									String mobileNumber=sc.nextLine();
									if(!mobileNumber.isEmpty()&& mobileNumber.matches("[6-9]\\d{9}$")) {
										eb.setMobile_No(mobileNumber);
										empMobNo = false;
									}else {
										System.out.println("Invalid format! Please enter a 10-digit mobile number starting with 6, 7, 8, or 9.(ex:9876543210):");
									}
							}
								
								} catch (Exception e) {
									e.printStackTrace();
									
								}
						System.out.println("*****Employee Mobile number Update Successfully*****");
						break;
						
						
					case 5:
						System.out.println("Enter the Date of birth is(DD/MM/YYYY):");
						 boolean validDob = false;
						 
				         while (!validDob) {
						 
					     String Dob = sc.nextLine();
					     try {
					   
				             
					    	 if(!Dob.isEmpty()&& Dob.matches("\\d{2}/\\d{2}/\\d{2}$")) {
				             eb.setDateof_birth(Dob);
				             validDob = true;
					    	 
				
					    	 }else {
				             System.out.println("Invalid date format. Please use DD/MM/YYYY.");
				         }
					     }
					    	 catch (Exception e) {
					    		 e.printStackTrace();
					    		 
					    	 }
				     }
				         System.out.println("*****Employee Date of Birth Update Successfully*****");
				         break;
					
					case 6:
						System.out.println("Enter employee address is:");
						boolean empAddressStatus=true;
						try {
							while(empAddressStatus) {
								String empAddr=sc.nextLine().toUpperCase();
								if(!empAddr.isEmpty() && empAddr.length() <= 100) {
									eb.setAddress(empAddr);
									empAddressStatus=false;
								}else {
									System.out.println(" Invalid address.spaces allowed (Max 50 characters).");
								}
							}
						}catch(Exception e) {
							e.printStackTrace();
						}
						System.out.println("*****Employee Address Update Successfully*****");
						break;
					case 7:
						System.out.println("Enter city is:");
						boolean empCityStatus=true;
						try {
							while(empCityStatus) {
								String empcity=sc.nextLine().toUpperCase();
								if(!empcity.isEmpty() && empcity.length() <= 50) {
									eb.setCity(empcity);
									empCityStatus=false;
								}else {
									System.out.println(" Invalid city . spaces allowed (Max 50 characters).");
								}
							}
						}catch(Exception e) {
							e.printStackTrace();
						}
						System.out.println("*****Employee City Update Successfully*****");
						break;
					case 8:
						System.out.println("Enter State is:");
						boolean empStateStatus=true;
						try {
							while(empStateStatus) {
								String empState=sc.nextLine().toUpperCase();
								if(!empState.isEmpty() && empState.length() <= 50) {
									eb.setState(empState);
									empStateStatus=false;
								}else {
									System.out.println(" Invalid State . spaces allowed (Max 50 characters).");
								}
							}
						}catch(Exception e) {
							e.printStackTrace();
						}
						System.out.println("*****Employee State Update Successfully*****");
						break;
					case 9:
						System.out.println("Enter Country is:");
						boolean empCountryStatus=true;
						try {
							while(empCountryStatus) {
								String empCountry=sc.nextLine().toUpperCase();
								if(!empCountry.isEmpty() && empCountry.length() <= 50) {
									eb.setCountry(empCountry);
									empCountryStatus=false;
								}else {
									System.out.println(" Invalid country. spaces allowed (Max 50 characters).");
								}
							}
						}catch(Exception e) {
							e.printStackTrace();
						}
						System.out.println("*****Employee Country Update Successfully*****");
						break;
						
						
						
						
						
						
					case 10:
						System.out.println("Exit program");
						found=false;
						break;
					
				}
				}
			int status=empDAO.update(eb);
				
				System.out.println("*****Employee Details Updated Successfully*****");
				
			
				break;    
					
			
		}
		}
		
		
			if(!record){
				System.out.println("Employee id is incorrect");
			}
		
		
		
		
		
	}

	@Override
	public void delete() {
		Scanner sc = new Scanner(System.in);
		System.out.println("*****Starting from delete operation*****");
		System.out.println("Enter Employee id:");
		int empid=sc.nextInt();
		int status=empDAO.delete(empid);
		
		if (0 < status) {
			System.out.println("*****Employee details Deleted sucessfully*****");
		} else {
			System.out.println("Not deleted id is incorrect....");
		}

		
	}

	@Override
	public void searchByEmailId() {
		Scanner sc=new Scanner(System.in);
		System.out.println("***Starting Search operation using email id***");
		System.out.println("Enter Employee email id is:");
		String empEmailId=sc.nextLine();
        if(!empEmailId.isEmpty()) {
        	
        ArrayList<Employeebo> emplist=empDAO.searchByEmailId(empEmailId);
        if (emplist != null && !emplist.isEmpty()) {
					for(Employeebo employee:emplist) {
						System.out.println("Employee Id is:"+employee.getEmployee_Id());
			    		System.out.println("Employee Name is:"+employee.getEmployee_Name());
			    		System.out.println("Employee Email Id is:"+employee.getEmail_Id());
			    		System.out.println("Employee password is:"+employee.getPassword());
			    		System.out.println("Employee Mobile Number is:"+employee.getMobile_No());
			    		System.out.println("Employee Date of birth is(DD/MM/YYYY):"+employee.getDateof_birth());
			    		System.out.println("Employee Address is:"+employee.getAddress());
			    		System.out.println("Employee city is:"+employee.getCity());
			    		System.out.println("Employee state is:"+employee.getState());
			    		System.out.println("Employee country is:"+employee.getCountry());
			    		//System.out.println();
			    		System.out.println("*****Search Operation Completed*****");
					 
					}
		
	}
        else {
			System.out.println("No employee record found with the given email ID....");
		}

}
	}




	
}
