package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.IEmployeeDAO;
import com.example.demo.model.Employee;

@Service("empService")
public class EmployeeServiceImpl implements IEmplyoeeMgmtService{
	  
	@Autowired
	private IEmployeeDAO empdao;
	
	  public List<Employee> featchAllEmployeeByDesgs(String desg1,String desg2) throws Exception{
		  
		  
		  desg1=desg1.toUpperCase();
		  desg2=desg2.toUpperCase();
		  List<Employee> list=empdao.getEmployeeByDesgs(desg1, desg2);
		  
		  return list;
	  }

}
