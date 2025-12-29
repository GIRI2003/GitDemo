package InterfaceConcept;

public class HDFC implements RBIGuideLines{

	@Override
	public void aadharMandatory() {
//		HDFC.UPILimit = 1000;
		System.out.println("Aadhar added");
		
	}

	@Override
	public void Panmandatory() {
		System.out.println("Pan card added");
		
	}

	protected static void Security() {
		System.out.println("User Account is Secure");
	}

	
	
}
