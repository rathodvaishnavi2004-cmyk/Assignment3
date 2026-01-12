package Medium_Level;

import java.util.Scanner;

public class EvenNumberInRange {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		System.out.println("Even Numbers : ");
		int num = read.nextInt();
		
		//Logic
		for (int i = 2; i <= num; i += 2) {
            System.out.print(i + " ");
        }
	        read.close();
	}
}
