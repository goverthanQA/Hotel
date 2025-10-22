package bank.com;

public class AxisBank extends BankInfo {
    
	@Override
	public void deposit() {
	           
		super.deposit("Axis"); 
	}
	
	public static void main(String[] args) {
		AxisBank A = new AxisBank();
		  A.saving();
		  A.fixed();
	      A.deposit();	  
	      
	      System.out.println("test");
	}
}
