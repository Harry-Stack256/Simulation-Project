package project2;

public class Customer {
	
	private int ID;

	public Customer(int ID) {
		
		
		
		this.ID= ID;
	}
     public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}

	@Override
	public String toString() {
		return "Customer "+ID;
	}
	
	
	

}
