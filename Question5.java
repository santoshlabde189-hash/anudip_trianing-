package learn;

import java.util.Scanner;

public class Question5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);  // to get data from users 
		System.out.println("Enter the Age : ");   // get age value 
		int age = sc.nextInt();
		System.out.println("Enter the gender : ");  // get gender information 
		char gender =sc.next().charAt(0);  // enter "M" or "F"
		sc.close();
		
		if (age > 60 ) {
			System.out.println("Rate is 5% for both male and female");
		}
		else if (age > 50) {
			if(gender == 'M') {
				System.out.println("Rate is 9 % for male ");
			}
			else {
				System.out.println("Rate is 9.5 % for male ");
			}
		}
		
	}

}
