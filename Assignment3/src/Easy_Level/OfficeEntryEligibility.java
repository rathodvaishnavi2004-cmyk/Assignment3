package Easy_Level;

import java.util.Scanner;

public class OfficeEntryEligibility {
	public static void main(String[] aegs) {
		Scanner read = new Scanner(System.in);
		
		//Input
		System.out.println("Enter The Entry Time ; ");
		int time=read.nextInt();
		
		//Condition
		if (time <= 9) {
            System.out.println("ALLOWED");
        } 
		else {
            System.out.println("LATE ENTRY");
        }
        read.close();
	}		
}


