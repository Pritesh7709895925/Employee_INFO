package EmployeeRepository;

import FieldGenerator.EmpField;

public class EmployeeINFO {
	EmpField EF = new EmpField();
	public EmpField getE1object() {
		EF.id=101;
		EF.Fname="Raj";
		EF.Lname="Gupta";
		EF.Address="Lakhnaw";
		EF.Salary=19000;
		return EF;
	}
	public EmpField getE2object() {
		EF.id = 102;
		EF.Fname="Devesh";
		EF.Lname ="Range";
		EF.Address="solapur";
		EF.Salary=52000;
		return EF;
	}
	public EmpField getE3object() {
		EF.id = 103;
		EF.Fname="Pritesh";
		EF.Lname ="Raut";
		EF.Address="Amravati";
		EF.Salary=100000;
		return EF;
	}
	
	

}
