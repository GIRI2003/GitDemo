package ExecptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryCatchException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		
		try {
			int number = sc.nextInt();
			int mod = number % 0;
			System.out.println(mod);
		}catch (InputMismatchException e) {
			System.err.println("Please enter an Integer");
		}catch (ArithmeticException e) {
			System.err.println("Cannot divisible by zero");
		}finally {
			sc.close();
		}
		System.out.println("Completed");

	}

}
