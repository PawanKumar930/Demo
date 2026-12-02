package com.example.demo;
import org.springframework.context.ApplicationContext;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.controller.OpretionController;
import com.example.demo.model.Employee;

@SpringBootApplication
public class Demoproject2Application {

	public static void main(String[] args) {
	ApplicationContext ctx=SpringApplication.run(Demoproject2Application.class, args);
	
	OpretionController controller=ctx.getBean("payroll",OpretionController.class);
	
	try {
		List<Employee> list=controller.showAllEmployee("CLERK","MANAGER");
		
		list.forEach(emp->{System.out.println(emp);});
	}catch(Exception e) {
		e.printStackTrace();
	}
	}

}
