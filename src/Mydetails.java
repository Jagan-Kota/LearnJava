import java.util.Scanner;

public class Mydetails {
	public static void main(String[] args) {
		
		/*
		 * String name = "Jagan"; int per = 75; boolean pass = true;
		 */
		
//		String name = args[0];
//		String per = args[1];
//		String pass = args[2];
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter your name:");
		String name = sc.next();
		System.out.println("Enter the your percentage :");

		String per = sc.next();
		System.out.println("pass or fail");

		String pass = sc.next();
		
		System.out.println("My name is:"+name+" -My percentage is "+per+"% -I cleared the exams "+pass);
		
	}

}
