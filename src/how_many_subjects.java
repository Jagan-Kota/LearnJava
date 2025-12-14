import java.util.Scanner;

public class how_many_subjects {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your name :");
		String na = sc.next();

		System.out.println("Enter your college name :");
		String c = sc.next();

		System.out.println("Enter how many subjects:");
		int n = sc.nextInt();

		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int total = 0;
		for (int k = 0; k < n; k++) {
			total = total + arr[k];

			if (arr[k] < 35) {
				System.out.println("Fail");
			} else if (arr[k] >= 35 && arr[k]<=80 ) {
				System.out.println("Pass");
			} 	
			else {
				System.out.println("Distinction");
			}
			

		}
		float percentage = total / n;

		System.out.println("Your name is:  " + na);
		System.out.println("Your college name is: " + c);
		System.out.println("Total Percentage is : " + percentage + "%");

		
		
		int k = 0;
		if (arr[k]<35) {
			System.out.println("Fail");
			}
		else if(arr[k]>=35 && arr[k]<=80 ){
		System.out.println("Pass");	
		}
		else {
			System.out.println("Distinction");
		}
	
	sc.close();
	}
}
