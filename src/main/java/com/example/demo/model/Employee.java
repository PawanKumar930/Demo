package com.example.demo.model;


public class Employee {

	private Integer empno;
	private String ename;
	private String job;
	private Double salary;
	private Integer deptNo;
	private Double grossSalary;
	private Double netSalary;
	public void setEmpno(Integer empno) {
		this.empno = empno;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public void setJob(String job) {
		this.job = job;
	}
	public void setSalary(Double salary) {
		this.salary = salary;
	}
	public void setDeptNo(Integer deptNo) {
		this.deptNo = deptNo;
	}
	public void setGrossSalary(Double grossSalary) {
		this.grossSalary = grossSalary;
	}
	public void setNetSalary(Double netSalary) {
		this.netSalary = netSalary;
	}
	@Override
	public String toString() {
		return "Employee [empno=" + empno + ", ename=" + ename + ", job=" + job + ", salary=" + salary + ", deptNo="
				+ deptNo + ", grossSalary=" + grossSalary + ", netSalary=" + netSalary + "]";
	}
	
	
}
