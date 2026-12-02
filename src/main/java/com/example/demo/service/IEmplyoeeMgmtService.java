package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Employee;

public interface IEmplyoeeMgmtService {

	  public List<Employee> featchAllEmployeeByDesgs(String desg1,String desg2) throws Exception;
}
