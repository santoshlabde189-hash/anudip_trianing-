package learning;


import java.util.Scanner;

public class ExpenseCalculator {

    // Method to accept expenses
    static void acceptExpenses(String names[], double prices[],
                               int n, Scanner sc) {

        for (int i = 0; i < n; i++) {

            System.out.print("Enter expense name: ");
            names[i] = sc.nextLine();

            System.out.print("Enter price: ");
            prices[i] = sc.nextDouble();
            sc.nextLine();
        }
    }

    // Method to calculate total
    static double calculateTotal(double prices[], int n) {

        double total = 0;

        for (int i = 0; i < n; i++) {
            total = total + prices[i];
        }

        return total;
    }

    // Method to display expenses
    static void displayExpenses(String names[], double prices[], int n) {

        System.out.println("\n----- EXPENSE LIST -----");

        for (int i = 0; i < n; i++) {
            System.out.println(names[i] + " : Rs. " + prices[i]);
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of expenses: ");
        int n = sc.nextInt();
        sc.nextLine();

        String names[] = new String[n];
        double prices[] = new double[n];

        acceptExpenses(names, prices, n, sc);

        displayExpenses(names, prices, n);

        double total = calculateTotal(prices, n);

        System.out.println("------------------------");
        System.out.println("Total Expense: Rs. " + total);

        sc.close();
    }
}
