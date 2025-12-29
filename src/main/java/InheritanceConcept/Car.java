package InheritanceConcept;

public class Car extends Vehicle{
	
	public void getColor() {
		System.out.println("Silver");
	}
	
	public void getFuelType() {
		System.out.println("Petrol");
	}
	
	public void applyBreak(){
		super.applyBreak();
//		System.out.println("Apply Break of Car");
	}
	
	public void SoundHorn(){
		super.applyBreak();
//		System.out.println("Apply Horn of Car");
	}

}
