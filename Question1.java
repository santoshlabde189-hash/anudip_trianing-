package learn;
import java.util.Scanner;

public class Question1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in); // to get data from users 
		System.out.println("Emter the number to check :");
		int number =sc.nextInt();
		sc.close();
		
		if (number%2==0) {
			int square =number*number;
			System.out.println("Square of number is : "+ square); //for square calculation of even number 
	}

}}
