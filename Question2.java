package learn;

import java.util.Scanner;

public class Question2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);     // to get number from user 
		System.out.println("Enter the number :");
		int number = sc.nextInt();
		sc.close();
		
		if (number > 0 ) {
			int cube = number*number*number; //number if 3 ^ 3 = 3 X 3 X 3 = 27  
			System.out.println("number is positive and cube of it is : "+cube);
		}
		else {
			int square = number*number; //number if 3 ^ 2 = 3 X 3 = 9 
			System.out.println("number is negative and cube of it is : "+square);
		}
	}

}
