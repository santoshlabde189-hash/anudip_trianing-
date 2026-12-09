package learn;

import java.util.Scanner;

public class Question4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the five numbers : ");
		int subject_1_marks= sc.nextInt();   // to get marks from users 
		int subject_2_marks= sc.nextInt();
		int subject_3_marks= sc.nextInt();
		int subject_4_marks= sc.nextInt();
		int subject_5_marks= sc.nextInt();
		sc.close();
		
		
		int total = subject_1_marks + subject_2_marks + subject_3_marks + subject_4_marks + subject_5_marks ; // total  marks sum 
		int average = total/5; 
		switch((int)average/10) {  // to convert in small range to avoid multiple case declaration eg. case 90,case 89,case 88..... 
		
			case 10 :
			case 9 :
				System.out.println("Grade A");
				break;
			case 8 :
				System.out.println("Grade B");
				break;
			case 7 :
				System.out.println("Grade C");
				break;
			case 6 :
				System.out.println("Grade D");
				break;
			case 5 :
				System.out.println("Grade E");
				break;
			default :
				System.out.println("Fail");
	}
		System.out.println("Total Marks :" + total);
		System.out.println("Average Marks :" + average);
		System.out.println("Subject Marks:");
		System.out.println("Subject 1 = " + subject_1_marks);
		System.out.println("Subject 2 = " + subject_2_marks);
		System.out.println("Subject 3 = " + subject_3_marks);
		System.out.println("Subject 4 = " + subject_4_marks);
		System.out.println("Subject 5 = " + subject_5_marks);
				
	}

}
