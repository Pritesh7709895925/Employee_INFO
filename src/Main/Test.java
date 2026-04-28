package Main;

import java.util.Scanner;

import EmployeeRepository.EmployeeINFO;
import FieldGenerator.EmpField;
import OutputHelper.Helper;

public class Test {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter employee name");
		String name = sc.next();
		EmployeeINFO EI= new EmployeeINFO();
		Helper hp = new Helper();
		switch (name) {
		case "E1": {
			EmpField E1 =EI.getE1object();
			hp.printEmployeeDetail(E1);
			
			break;
			
		}
		case "E2" :{
			EmpField E2 = EI.getE2object();
			hp.printEmployeeDetail(E2);
			break;
		}
		case "E3" : {
			EmpField E3 = EI.getE3object();
			hp.printEmployeeDetail(E3);
			break;
		}
				default:
			System.err.println("please enter correct name");
		}
		
		
		
	}

}
