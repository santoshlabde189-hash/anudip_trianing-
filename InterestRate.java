package mandip;

import java.util.Scanner;

class InterestRate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your gender (M/F): ");
        char gender = sc.next().charAt(0);

        if (age < 60) {
            System.out.println("Rate of Interest = 5%");
        } else {
            if (gender == 'M' || gender == 'm') {
                System.out.println("Rate of Interest = 9%");
            } else if (gender == 'F' || gender == 'f') {
                System.out.println("Rate of Interest = 9.5%");
            } else {
                System.out.println("Invalid Gender");
            }
        }

        sc.close();
    }
}
