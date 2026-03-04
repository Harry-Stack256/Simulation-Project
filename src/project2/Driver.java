
package project2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Driver {
	private static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		
		
		write_Prompts();
		while(true) {
			
			
		 Simulation_Parameters start =  simulation_parameters();
		 
		 
		Simulation sim = new Simulation(
				start.getLength_of_Simulation(),
				start.getAvgTimeBetweenDialIns(),
				start.getAvgConnectionTime(),
				start.getNumberOfModems(),start.getCapacity());
		
		
		sim.simulation_engine();
		
		
			
		boolean yes= true;
		boolean decide= false;
		System.out.println("Number of customers left in the waiting queue= "+sim.getWaiting_queue_size());
		
		String Percentage_Modums_busy = String.format("%.2f", sim.getPercentage_Modums_busy());
		
		String Average_Wait_Time = String.format("%.2f",sim.getAverage_Wait_Time() );
		System.out.println("Percentage of time modems were busy "+Percentage_Modums_busy);		
		System.out.println("Average wait time = "+Average_Wait_Time);
		writeReport(sim);
		while(!decide) {
		String run_Again= InputValidator.valid_String("Run simulation again, yes (or no)?: ");
		if(run_Again.equalsIgnoreCase("no")) {
			decide=true;
			yes = false;
		}else if(run_Again.equalsIgnoreCase("yes")) {
			decide=true;
		}
		
		}
		
		if(!yes) {
			System.out.println("Simulation is complete: Summary in file\r\n"
					+ "report.txt") ;
			return;
		}
		
		
		}
		 
		 
		}
	public static void write_Prompts() {
		String[] messages = {
			    "1- Length of simulation",
			    "2- Average time between dial-in attempts",
			    "3- Average connection time",
			    "4- Number of modems in the bank",
			    "5- Size of the waiting queue, -1 for an infinite queue",
			    "6-  Average wait time",
			    "7- Percentage of time modems were busy",
			    "8- Number of customers left in the waiting queue"
			};
		
		
        String fileName = "report.txt";

        try (PrintWriter  writer = new PrintWriter (new FileWriter(fileName))) {
            for(int x =0; x<messages.length;x++) {
            	writer.println(messages[x]);
            	 
            	
            	
            }
            for(int j=1;messages.length>=j;j++) {
            	writer.printf("%3d |",j);
            	
            }
            
            writer.println();
            writer.print("-----------------------------------------");
            writer.println();
            
          //  System.out.println("Data successfully written to " + fileName);
            writer.close();
        } catch (IOException e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
		
		
		
		
		
	}
	//This method is used after all of the simulations have been done and we 
	//right all the data into into the right categories e.g 1 length of 
	public static void writeReport( Simulation sim) {
		
		 String fileName = "report.txt";
              
		 sim.getLength_of_Simulation(); //int 
		 sim.getAvgTimeBetweenDialIns(); //double
		 sim.getAvgConnectionTime(); //int
		 sim.getNumberOfModems();//int 
		 sim.getWaitingQueue().getCapacity();//int 
		 sim.getAverage_Wait_Time(); //double
		 sim.getPercentage_Modums_busy();//double
		 sim.getWaiting_queue_size();//int
		 
	        try (PrintWriter  writer = new PrintWriter (new FileWriter(fileName,true))) {
	           
	        	writer.printf(
	        		    "%2d | %.1f | %2d | %2d | %2d | %.2f | %.2f | %2d%n",
	        		    sim.getLength_of_Simulation(),
	        		    sim.getAvgTimeBetweenDialIns(),
	        		    sim.getAvgConnectionTime(),
	        		    sim.get_Capacity_of_Modems(),
	        		    sim.getWaitingQueue().getCapacity(),
	        		    sim.getAverage_Wait_Time(),
	        		    sim.getPercentage_Modums_busy(),
	        		    sim.getWaiting_queue_size()
	        		);
	            
	          //  System.out.println("Data successfully written to " + fileName);
	            writer.close();
	        } catch (IOException e) {
	            System.err.println("An error occurred: " + e.getMessage());
	            e.printStackTrace();
	        }
		
		
	}
	
	//This method gets the parameters for are simulation
	public static   Simulation_Parameters  simulation_parameters() 
	{
		boolean running=true;
		while(running) {
			
			try {
		int length = intData("Give the length of the Simulation: ");
		
		double averageTime = doubleData("Enter the average time between dial-in attempts: ");
		
		 
		
		int connectionTime = intData("Enter the average connection time: ");
		
		
		int modems = intData("Enter the number of modems: ");
		
		
		System.out.println("Enter the size of the waiting queue, -1 for an infinite queue: ");
		String waiting_Queue_size = sc.nextLine().trim();
		
		if(waiting_Queue_size.isBlank()) {
			
			throw new IllegalArgumentException("You have a empty String");
		}
		
	    int capacity = Integer.parseInt(waiting_Queue_size);
		//negative  1 is the exception to the rule so if its negative and its not the exception throw
	    //a exception lol 
		if(isNegative(capacity)&&capacity!=-1) {
			throw new IllegalArgumentException("You can't put a neagtive number that's not -1");
			
		}
		
		   
		 
		  Simulation_Parameters sim = new Simulation_Parameters(length, averageTime, connectionTime,modems,capacity);
	     if(sim.getAvgTimeBetweenDialIns()>1||sim.getAvgConnectionTime()>=10) {
	       	throw new IllegalArgumentException("Average Dail attempts are to high or Average Connection Time is too high");
	        	
	       }
	        return new Simulation_Parameters(length, averageTime, connectionTime,modems,capacity);
		    
		
			}catch(NumberFormatException e) {
				
				System.out.println(e.getMessage());
			}
			
			catch(IllegalArgumentException e ) {
				System.out.println(e.getMessage());
				
				
			}
		
		}
				
		return null;
	}
	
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
