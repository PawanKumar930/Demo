package com.example.demo.dao;

import java.util.List;

import com.example.demo.model.Employee;


public interface IEmployeeDAO {
  public List<Employee> getEmployeeByDesgs(String desg1,String desg2) throws Exception;
	  
  
}
