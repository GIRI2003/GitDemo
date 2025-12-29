package InterfaceConcept;

public interface RBIGuideLines {

	int UPILimit = 10000;
	
	public void aadharMandatory();
	
	public void Panmandatory();

	public static void HomeLoan() {
		System.out.println("Home Loan Given");
	}
	
	public static void CarLoan() {
		System.out.println("Car Loan Given");
	}
	
}
