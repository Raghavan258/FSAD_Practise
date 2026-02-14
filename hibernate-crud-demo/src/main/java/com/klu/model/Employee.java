package com.klu.model;
import javax.persistence.*;

@Entity
@Table(name="emp")
public class Employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int empid;
	private String empname;
	private double empsalary;
	@ManyToOne
	@JoinColumn(name="deptid")
	private Department department;
	
	public void setEmployeeName(String empname) {
		this.empname=empname;
	}
	public String getEmployeeName() {
		return empname;
	}
	public void setEmployeeId(int empid) {
		this.empid=empid;
	}
	public int getEmployeeIdd() {
		return empid;
	}
	public void setEmployeeSalary(double empsalary) {
		this.empsalary=empsalary;
	}
	public double getEmployeeSalary() {
		return empsalary;
	}
	
}
