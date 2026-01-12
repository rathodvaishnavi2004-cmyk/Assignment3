package Medium_Level;

import java.util.Scanner;

public class ATM_WithdrawalSimulation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		 // Input
        int balance = sc.nextInt();
        int withdrawalAmount = sc.nextInt();

        // Logic
        if (withdrawalAmount % 100 != 0) {
            System.out.println("INVALID AMOUNT");
        } 
        else if (balance >= withdrawalAmount) {
            System.out.println("INSUFFICIENT BALANCE");
        }
        else {
            System.out.println("WITHDRAWAL SUCCESSFUL");
        }

        sc.close();
    }
}


