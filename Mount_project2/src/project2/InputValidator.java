package project2;

import java.util.Scanner;

public class InputValidator {
	static private Scanner sc= new Scanner(System.in);
	
	public static int intData(String prompt) {
		String num = "";
		int data=0;
		boolean running = true;
		while(running) {
			try {
			System.out.println(prompt);
			num = sc.nextLine().trim();
			if(num.isBlank()) {
				throw new NumberFormatException("You have to put a Integer");
			}
			
			
			data = Integer.parseInt(num);
			if(isNegative(data)) {
				throw new IllegalArgumentException("You can't put a neagtive number");
			}
			
			
			
			running = false;
			}catch(NumberFormatException e) {
				System.out.println(e.getMessage());
			}catch(IllegalArgumentException e ) {
				
				System.out.println(e.getMessage());
			}
			
		}
		return data;
		
		
		
	}
	public static String valid_String(String prompt) {
		
		while(true) {
			System.out.print(prompt);
			String word = sc.nextLine().trim();	
		if(!word.isBlank()) {
			return word;
			
		}
		
		}
		
		
	}
	public static boolean isNegative(int num) {
		
		return 0>num;
	}
   public static boolean isNegative( double num) {
		
		return 0>num;
	}
   
	public static double doubleData(String prompt) {
		String num = "";
		double data=0;
		boolean running = true;
		while(running) {
			try {
			System.out.println(prompt);
			num = sc.nextLine().trim();
			if(num.isBlank()) {
				throw new NumberFormatException("You have to put a Double");
			}
			
			data = Double.parseDouble(num);
			if(isNegative(data)) {
				throw new IllegalArgumentException("You can't put a neagtive number");
			}
			running = false;
			}catch(NumberFormatException e) {
				System.out.println(e.getMessage());
			}catch(IllegalArgumentException e) {
				
				System.out.println(e.getMessage());
			}
			
		}
		return data;
		
		
		
	}
	
	

}
