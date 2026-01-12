package Easy_Level;

import java.util.Scanner;

public class DayTypeIdentifier {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		System.out.println("Enter The Day :");
		int day = read.nextInt(); //Read Integer(1-7)
		
		switch(day) {
		  case 1://Monday
		  case 2://Tuesday
		  case 3://Wednesday	
		  case 4://Thursday
		  case 5://Friday
			  //Output
			  System.out.println("WORKING DAY");
			  break;
			  
		  case 6://Saturday
		  case 7://Sunday	  
			  System.out.println("WEEKEND");
			  break;
			  default:	  
		}
		read.close();
	}

}
