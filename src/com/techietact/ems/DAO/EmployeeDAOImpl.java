package com.techietact.ems.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.techietact.ems.Bo.Employeebo;
import com.techietact.ems.utils.DBConnection;



public class EmployeeDAOImpl implements EmployeeDAO {

	@Override
	public int create(Employeebo empbo) {
		int status=0;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/emsjdbc", "root", "admin");
			//Connection con=DBConnection.createConnection();
			String sql="insert into employee(employee_Name,email_Id,password,mobile_No,dateof_Birth,address,city,state,country) "
					+ "values(?,?,?,?,?,?,?,?,?)";
			
			PreparedStatement ps=con.prepareStatement(sql);
			
			
			ps.setString(1, empbo.getEmployee_Name());
			ps.setString(2, empbo.getEmail_Id());
			ps.setString(3, empbo.getPassword());
		    ps.setString(4, empbo.getMobile_No());
			ps.setString(5, empbo.getDateof_birth());
			ps.setString(6,empbo.getAddress());
			ps.setString(7, empbo.getCity());
			ps.setString(8, empbo.getState());
			ps.setString(9, empbo.getCountry());
			
			status=ps.executeUpdate();
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return status;
	}

	@Override
	public int update(Employeebo empbo) {
		int status=0;
		try {
			Connection con=DBConnection.createConnection();
			String sql="update employee SET employee_Name=?,email_Id=?,password=?,mobile_No=?,dateof_Birth=?,address=?,city=?,state=?,country=? where employee_Id=?";
					
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setString(1, empbo.getEmployee_Name());
			ps.setString(2, empbo.getEmail_Id());
			ps.setString(3, empbo.getPassword());
		    ps.setString(4, empbo.getMobile_No());
			ps.setString(5, empbo.getDateof_birth());
			ps.setString(6,empbo.getAddress());
			ps.setString(7, empbo.getCity());
			ps.setString(8, empbo.getState());
			ps.setString(9, empbo.getCountry());
			ps.setInt(10, empbo.getEmployee_Id());
					
			status=ps.executeUpdate();
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public ArrayList<Employeebo> read() {
		ArrayList<Employeebo> emplist=new ArrayList<Employeebo>();
		
		try {
		Connection con=DBConnection.createConnection();
		String sql="select*from employee";
		PreparedStatement  ps=con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
			Employeebo empbo=new Employeebo();
			empbo.setEmployee_Id(rs.getInt(1));
			empbo.setEmployee_Name(rs.getString(2));
			empbo.setEmail_Id(rs.getString(3));
			empbo.setPassword(rs.getString(4));
			empbo.setMobile_No(rs.getString(5));;
			empbo.setDateof_birth(rs.getString(6));;
			empbo.setAddress(rs.getString(7));
			empbo.setCity(rs.getString(8));
			empbo.setState(rs.getString(9));
			empbo.setCountry(rs.getString(10));
			
			emplist.add(empbo);
		}
		
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
			
		return emplist;
	}
	@Override
	public Employeebo viewById(int empid) {
		Employeebo empbo=new Employeebo();
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/emsjdbc", "root", "admin");
		//Connection con=DBConnection.createConnection();

		String sql="select*from employee where employee_Id=?";
		PreparedStatement ps = con.prepareStatement(sql);
		
		
		ps.setInt(1, empid);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			empbo.setEmployee_Id(rs.getInt(1));
			empbo.setEmployee_Name(rs.getString(2));
			empbo.setEmail_Id(rs.getString(3));
			empbo.setPassword(rs.getString(4));
			empbo.setMobile_No(rs.getString(5));;
			empbo.setDateof_birth(rs.getString(6));;
			empbo.setAddress(rs.getString(7));
			empbo.setCity(rs.getString(8));
			empbo.setState(rs.getString(9));
			empbo.setCountry(rs.getString(10));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
		return empbo;
	}

	@Override
	public int delete(int empid) {
		int status=0;
		try {
		Connection con=DBConnection.createConnection();
		String sql="delete from employee where employee_Id=" +empid;
		Statement st=con.createStatement();
		status = st.executeUpdate(sql);
		}
		catch(Exception e){
			e.printStackTrace();	
		}
		return status;
	}

	@Override
	public ArrayList<Employeebo> searchByEmailId(String empEmailId) {
		ArrayList<Employeebo> emplist=new ArrayList<Employeebo>();
		
		
		try {
		
		     Connection con=DBConnection.createConnection();
		     //String empEmailId;
			 String sql="select*from employee where email_Id= '"+empEmailId+"' ";
		      Statement st=con.createStatement();
		     
	          ResultSet rs=st.executeQuery(sql);
	          
	          while(rs.next()) {
	        	  
	        	Employeebo empbo=new Employeebo();
	        	empbo.setEmployee_Id(rs.getInt(1));
				empbo.setEmployee_Name(rs.getString(2));
				empbo.setEmail_Id(rs.getString(3));
				empbo.setPassword(rs.getString(4));
				empbo.setMobile_No(rs.getString(5));;
				empbo.setDateof_birth(rs.getString(6));;
				empbo.setAddress(rs.getString(7));
				empbo.setCity(rs.getString(8));
				empbo.setState(rs.getString(9));
				empbo.setCountry(rs.getString(10));
	        	 
	  			emplist.add(empbo);
	        	  
	        	  
	          }
	          
		
		    } catch (SQLException e) {
			  
			e.printStackTrace();
		   }
		
		
		return emplist;
	}
		
		

		
		
}