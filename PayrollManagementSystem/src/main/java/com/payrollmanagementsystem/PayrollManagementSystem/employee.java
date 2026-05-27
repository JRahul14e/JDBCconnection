package com.payrollmanagementsystem.PayrollManagementSystem;

public class employee {
	private int empId;
	private String empName;
	private String department;
	private double basicSalary;
	private double tax;
	private double bonus;
	private double netSalary;
	
	public employee(int empId, String empName, String department, double basicSalary, double tax, double bonus) {
		this.empId = empId;
		this.empName = empName;
		this.department = department;
		this.basicSalary = basicSalary;
		this.bonus = bonus;
		this.tax = tax;
	}
	public int getempId(){
		return empId;
	}
	public String getempName() {
		return empName;
	}
	public String getdepartment() {
		return department;
	}
	public double getbasicSalary() {
		return basicSalary;
	}
	public double gettax() {
		return tax;
	}
	public double getbonus() {
		return bonus;
	}
	public double netSalary() {
		return netSalary;
	}
	public void setBonus(double bonus) {
		this.bonus=bonus;
	}
	public void setnetSalary(double netSalary) {
		this.netSalary=netSalary;
	}
	public double getnetSalary() {
		// TODO Auto-generated method stub
		return 0;
	}
}
