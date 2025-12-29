package InterfaceConcept;

public class Customer {

	public static void main(String[] args) {
		
		  HDFC mybank = new HDFC(); 
		  mybank.aadharMandatory(); 
		  mybank.Panmandatory();
		  System.out.println("UPI Limit is: "+HDFC.UPILimit);
		  RBIGuideLines.HomeLoan();
		  RBIGuideLines.CarLoan();
		  HDFC.Security();
		
	}
	
}
