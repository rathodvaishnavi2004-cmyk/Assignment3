package Easy_Level;

import java.util.Scanner;

public class First_N_NaturalNumbers {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		System.out.println("Enter The Number :");
		int num = read.nextInt();
		
		for(int i = 1;i <= num;i ++) {
			System.out.print(i);
			
		}
		read.close();
	}

}
