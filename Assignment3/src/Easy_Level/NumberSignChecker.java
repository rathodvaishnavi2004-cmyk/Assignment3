package Easy_Level;

import java.util.Scanner;

public class NumberSignChecker {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		System.out.println("Enter The Number");
		int num = read.nextInt();
		
		//Condition
		if(num>0) {
			System.out.println("POSITIVE");
		}
		else if(num<0) {
			System.out.println("NEGATIVE");
		}
		else {
			System.out.println("ZERO");
		}
		read.close();
	}
}
