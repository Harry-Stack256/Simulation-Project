package project2;

public class Simulation_Parameters {
	private int length_of_Simulation;
	private double avgTimeBetweenDialIns;
	private int avgConnectionTime;
	 private int numberOfModems;
	private  int capacity;
	public Simulation_Parameters(int length_of_Simulation, double avgTimeBetweenDialIns, int avgConnectionTime,
			int numberOfModems, int capacity) {
		
		this.length_of_Simulation = length_of_Simulation;
		this.avgTimeBetweenDialIns = avgTimeBetweenDialIns;
		this.avgConnectionTime = avgConnectionTime;
		this.numberOfModems = numberOfModems;
		this.capacity = capacity;
	}
	public int getLength_of_Simulation() {
		return length_of_Simulation;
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
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	@Override
	public String toString() {
		return "Simulation_Parameters [length_of_Simulation=" + length_of_Simulation + ", avgTimeBetweenDialIns="
				+ avgTimeBetweenDialIns + ", avgConnectionTime=" + avgConnectionTime + ", numberOfModems="
				+ numberOfModems + ", capacity=" + capacity + "]";
	}
	
	
	
	

}
