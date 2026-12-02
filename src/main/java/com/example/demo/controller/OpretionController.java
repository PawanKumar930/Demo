package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.demo.model.Employee;
import com.example.demo.service.IEmplyoeeMgmtService;

@Controller("payroll")
public class OpretionController {
   @Autowired
      private IEmplyoeeMgmtService service;
   
   public List<Employee> showAllEmployee(String desg1,String desg2)throws Exception{
	   
	   List<Employee> list=service.featchAllEmployeeByDesgs(desg1, desg2);
	   return list;
	   
   }
}
