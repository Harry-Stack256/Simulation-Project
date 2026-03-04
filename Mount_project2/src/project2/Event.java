package project2;

public class Event implements Comparable<Event> {
	
	boolean dailIn;
	int time;
	Customer client;
	int leavingTime;
	
	public int getLeavingTime() {
		return leavingTime;
	}




	public void setLeavingTime(int leavingTime) {
		this.leavingTime = leavingTime;
	}




	@Override
	public String toString() {
		return "Event [ dailIn=" + dailIn + ", time=" + time + "]";
	}




	public Event(boolean type ,int time ,Customer client) {
		
		this.time=time;
		this.dailIn= type;
		this.client=  client;
		
		 
	}
	
	public boolean isDailIn() {
		return dailIn;
	}
	public Customer getCustomer() {
		
		return this.client;
	}




	public void setDailIn(boolean dailIn) {
		this.dailIn = dailIn;
	}




	public int getTime() {
		return time;
	}




	public void setTime(int time) {
		this.time = time;
	}




	public int compareTo(Event t) {
		//negative if the current object is less then the event
		//0 if they are equal and positive if the current object is greater 
		//if nothing happens in theses two if branchs would just return zero
		if(this.time>t.time) {
			return 1 ;
		}else if(this.time<t.time) {
			
			return -1;
		}
		
		if(this.time==t.time) {
			
			if(this.dailIn&&!t.dailIn) {
				
				return 1;
			}
			else if(!this.dailIn&&t.dailIn) {
				return-1;
			}
		}
		
		return 0;
		
	}
}
