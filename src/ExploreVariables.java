import java.util.Scanner;

public class ExploreVariables {
	public static void main(String[] args) {
		
		
		Scanner scan = new Scanner (System.in);
		String name = scan.next();
		int number = 949165446;
		boolean instructor = true;
		
		float markspercentage = 75.6f;
		boolean distinction = false;
		
		String collegeName = args[0];
		String departmentName = "ECE";
		
		int passesoutyear = 2024;
		
		String address = "Kavali, Nellore";
		
		System.out.println("Enter 1st suject marks");
		int a = scan.nextInt();
		
		System.out.println("Enter 2nd suject marks");
		int b = scan.nextInt();

		System.out.println("Enter 3rd suject marks");
		int c = scan.nextInt();
		
		System.out.println("Enter 4th suject marks");
		int d = scan.nextInt();
		
		System.out.println("Enter 5th suject marks");
		int e = scan.nextInt();
		
		String status =null;
		
		int total = a+b+c+d+e;
		
		float percentage = total/5;
		
		 if (percentage>=35) {
			 status = "pass";
		 }
		 
		 else {
			 status ="Fail";
		 }

		System.out.println(name+" from "+collegeName+" is "+status);
		
		scan.close();
		
		
		
	}

}
