package OutputHelper;

import FieldGenerator.EmpField;

public class Helper {
	public void printEmployeeDetail(EmpField E) {
		System.out.println("id>>>"+E.id);
		System.out.println("Fname>>>"+E.Fname);
		System.out.println("Lname>>>"+E.Lname);
		System.out.println("Adress>>>"+E.Address);
		System.out.println("Salary>>>"+E.Salary);
		
	}

}
