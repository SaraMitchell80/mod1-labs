package lab08;

import java.util.ArrayList;

public class Manager extends Employee {

	public Manager(String name, String jobTitle) {
		super(name, jobTitle);
	}

	private ArrayList<Employee> employees = new ArrayList<>();
	
	public void addEmployee(Employee emp) {
		employees.add(emp);
	}
	public ArrayList<Employee> getEmployees() {
		return employees;
	}
	
	@Override
	public String getInfo() {
		String info = super.getInfo();
		for (Employee emp : employees) {
				info += emp.getInfo();
		}
		return info;
	}

 }
