package learn;

import java.util.Scanner;

public class Queation3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); //to get data from users 
		System.out.println("Enter the number :");
		int number = sc.nextInt();
		sc.close();
		
		if (number > 0 ) {  // if number is greater than 0 then positive 
			System.out.println("Positive number!!");
		}
		else if(number < 0 ){	// if number is lesser than 0 then negative  
			System.out.println("Negative number!!"); 
		}
		else{   // if number is nor  greater than  or nor less then neutral  
			System.out.println("Neutral number!!");
		}
		

	}

}
