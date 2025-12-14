import java.util.Scanner;

public class Calculate_percentage {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your name: ");
		String j = sc.next();

		System.out.println("Enter 1St subject  marks");
		int a = sc.nextInt();

		System.out.println("Enter  2nd subject marks");
		int b = sc.nextInt();

		System.out.println("Enter 3rd subject marks");
		int c = sc.nextInt();

		System.out.println("Enter 4rd subject marks");
		int d = sc.nextInt();

		System.out.println("Enter 5rd subject marks");
		int e = sc.nextInt();

		int s = a + b + c + d + e;
		System.out.println("Hi " + j);

		System.out.println("Your Marks is:" + s);
		int p = s / 5;
		System.out.println("Your Percentage is: " + p + "%");

		if (p >= 35) {
			System.out.println("You pass with " + p + "%");

		} else {
			System.out.println("you are fail with " + p + "%");
		}
		sc.close();

	}

}
