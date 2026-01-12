package Easy_Level;

import java.util.Scanner;

public class PasswordLengthCheck {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		System.out.println("Check The Password Length :");
		int length = read.nextInt();
		
		//Condition
		if(length >= 8) {
			System.out.println("STRONG PASSWORD");
		}
		else {
			System.out.println("WEEK PASSWORD");
		}
		read.close();
	}
}
