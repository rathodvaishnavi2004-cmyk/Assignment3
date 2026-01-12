package Medium_Level;

import java.util.Scanner;

public class EmployeePerformanceRating {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//Input
		System.out.println("Enter The Employee Performance Rating :");
		int rating = sc.nextInt();
		
		if(rating>=75) {
			System.out.println("EXCELLENT");
		}
		else if(rating>=50) {
			System.out.println("GOOD");
		}
		else {
			System.out.println("NEED IMPROVEMENT");
		}
		sc.close();
	}

}
