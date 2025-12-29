package InheritanceConcept;

public class Innova extends Car{
	
	int carPrice = 750000;
	
	public static void main(String[] args) {
		
		Innova myCar = new Innova();
		
		  int myCarPrice = myCar.carPrice; 
		  System.out.println(myCarPrice);
		  myCar.getColor(); 
		  myCar.getFuelType(); 
		  myCar.applyBreak();
		  myCar.SoundHorn();
	}
	
}
