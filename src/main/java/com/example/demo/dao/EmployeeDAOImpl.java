package com.example.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Employee;

@Repository("empDAO")
public class EmployeeDAOImpl implements IEmployeeDAO {
 private static final String GET_EMPS_QUERY="SELECT EMPNO,JOB,SAL,DEPTNO FROM EMP WHERE JOB IN(?,?) ORDER BY JOB";
	
 @Autowired
 private DataSource ds;
 public List<Employee> getEmployeeByDesgs(String desg1,String desg2) throws Exception {

	    List<Employee> list = new ArrayList<>();

	    try (Connection con = ds.getConnection();
	         PreparedStatement ps = con.prepareStatement(GET_EMPS_QUERY)) {

	        ps.setString(1, desg1);
	        ps.setString(2, desg2);

	        try(ResultSet rs = ps.executeQuery()) {

	            while(rs.next()) {

	                Employee emp = new Employee();

	                emp.setEmpno(rs.getInt(1));
	                emp.setJob(rs.getString(2));
	                emp.setSalary(rs.getDouble(3));
	                emp.setDeptNo(rs.getInt(4));

	                list.add(emp);
	            }
	        }

	    } catch(SQLException se) {
	        se.printStackTrace();
	        throw se;
	    }

	    return list;
	}
}
