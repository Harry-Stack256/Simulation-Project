package project2;

import java.util.Scanner;

public class Simulation {
	private  int length_of_Simulation;
	private double avgTimeBetweenDialIns;
	private int avgConnectionTime;
	private  int numberOfModems;
	//this is the timeUnit
	private int counter=0;
	private WaitingQueue<Event> waitingQueue;
	private EventQueue<Event> eventQueue;
	private double average_Wait_Time;
	//this shows the percentage of time modums were busy
	private double  percentage_Modums_busy;
	private int waiting_queue_size=0;
	private int total_waiting=0;
	private int exit =0;
	private int total;
	private final int capacity ;
	
	public int getWaiting_queue_size() {
		return waitingQueue.size();
	}

	public void setWaiting_queue_size(int waiting_queue_size) {
		this.waiting_queue_size = waiting_queue_size;
	}

	private int ID= 1000;
	
	//when you make the simlaution object you get the agurments you need then
	//then get a refrence to eventQueue object that I make in the method where I'm using 
	//a simulation object
	public Simulation(int length_of_Simulation, double avgTimeBetweenDialIns, int avgConnectionTime,
			int numberOfModems, int capacity) {
		
		this.length_of_Simulation = length_of_Simulation;
		this.avgTimeBetweenDialIns = avgTimeBetweenDialIns;
		this.avgConnectionTime = avgConnectionTime;
		this.numberOfModems = numberOfModems;
		 this.capacity = numberOfModems;
		 waitingQueue= new WaitingQueue(capacity);
		  eventQueue = new EventQueue();
		
		}
	public int get_Capacity_of_Modems() {
		return capacity;
	}
	
	//This the logic we be using in are main 
	public  void  simulation_engine() {
		
		 Poisson arrivals = new Poisson(1/avgTimeBetweenDialIns);
		 Poisson connect_Time = new Poisson(avgConnectionTime);
		
		for(int x=0; x<length_of_Simulation;x++) {
			 
			  int arrivals_in_loop= arrivals.nextInt();
			  
			  
			 for(int j =0;j<arrivals_in_loop;j++) {
				 eventQueue.offer(new Event(true,x,new Customer(ID)));
				 ID++;
			 }
		 }
		
		
		while(length_of_Simulation>counter) {
			
			while(!eventQueue.empty()&&eventQueue.peek().time==counter) {
				
				Event customer = eventQueue.poll();
				
				 if(customer.dailIn) {
					 if(numberOfModems==0) {
							//we now need to check the waiting queue to see 
							//if its full if it is 
							
							if(!waitingQueue.isFull()) {
							waitingQueue.offer(customer);
							
							}else {
								
								System.out.println(customer.getCustomer()+" was denied at time unit "+counter);
								
							}
						}else { 
						
							//CALCULATE THE VARIABLES FOR THE hang up event 
							Poisson connection = new Poisson(avgConnectionTime);
							int customer_connectionTime= counter+ connection.nextInt();
							//! dailin = hangup 
							customer.setDailIn(false);
							customer.setTime(customer_connectionTime);
							eventQueue.offer(customer);
							
							
								
								
							
							
							
							numberOfModems--;
							}
							}else {
						//if its not a dial in aka a hang up a modems becomes free
						
						numberOfModems++;
						
						//we now poll from the waiting 
			              while(!waitingQueue.empty()&&numberOfModems!=0) {
							Event waitingCustomer= waitingQueue.poll();
							waitingCustomer.setLeavingTime(counter);
							total_waiting = total_waiting + (waitingCustomer.getLeavingTime()-waitingCustomer.getTime());
							exit++;
							Poisson connection = new Poisson(avgConnectionTime);
							int customer_connectionTime= counter+ connection.nextInt();
							//! dial-in = hang-up event 
							waitingCustomer.setDailIn(false);
							waitingCustomer.setTime(customer_connectionTime);
							eventQueue.offer(waitingCustomer);
							
							numberOfModems--;
							}
                       }
					}
			
			total = total +process_Busy();
			counter++;
			}
		}
	///This is just for getting info 
	public int getLength_of_Simulation() {
		return length_of_Simulation;
	}
	//this process how many of the modums of busy
	private int process_Busy() {
		return capacity-numberOfModems;
	}
	public void setLength_of_Simulation(int length_of_Simulation) {
		this.length_of_Simulation = length_of_Simulation;
	}
	public double getAvgTimeBetweenDialIns() {
		return avgTimeBetweenDialIns;
	}
	public void setAvgTimeBetweenDialIns(double avgTimeBetweenDialIns) {
		this.avgTimeBetweenDialIns = avgTimeBetweenDialIns;
	}
	public int getAvgConnectionTime() {
		return avgConnectionTime;
	}
	public void setAvgConnectionTime(int avgConnectionTime) {
		this.avgConnectionTime = avgConnectionTime;
	}
	public int getNumberOfModems() {
		return numberOfModems;
	}
	public void setNumberOfModems(int numberOfModems) {
		this.numberOfModems = numberOfModems;
	}
	public int getCounter() {
		return counter;
	}
	public void setCounter(int counter) {
		this.counter = counter;
	}
	public WaitingQueue<Event> getWaitingQueue() {
		return waitingQueue;
	}
	public void setWaitingQueue(WaitingQueue<Event> waitingQueue) {
		this.waitingQueue = waitingQueue;
	}
	public EventQueue<Event> getEventQueue() {
		return eventQueue;
	}
	public void setEventQueue(EventQueue<Event> eventQueue) {
		this.eventQueue = eventQueue;
	}
	public double getAverage_Wait_Time() {
		if(exit==0.0) {
			
			return 0.0;
		}
		return (double )total_waiting/exit;
		 
	}
	public void setAverage_Wait_Time(double average_Wait_Time) {
		this.average_Wait_Time = average_Wait_Time;
	}
	public double getPercentage_Modums_busy() {
		return ((double)total/(capacity *length_of_Simulation))*100;
	}
	public void setPercentage_Modums_busy(double percentage_Modums_busy) {
		this.percentage_Modums_busy = percentage_Modums_busy;
	}

	@Override
	public String toString() {
		return "Simulation [length_of_Simulation=" + length_of_Simulation + ", avgTimeBetweenDialIns="
				+ avgTimeBetweenDialIns + ", avgConnectionTime=" + avgConnectionTime + ", numberOfModems="
				+ numberOfModems + ", counter=" + counter + " " + ", average_Wait_Time=" + average_Wait_Time + ", percentage_Modums_busy="
				+ percentage_Modums_busy + ", waiting_queue_size=" + waiting_queue_size + ", total_waiting="
				+ total_waiting + ", exist=" + exit + ", total=" + total + ", ID=" + ID + "]";
	}

	
	
	
	
	
	
	
	

}
