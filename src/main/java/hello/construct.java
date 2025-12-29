package hello;

public class construct {
	
	public construct(int number) {
		this.a=number;
	}
	public construct(String myName, int number1) {
		this.name=myName;
		this.a=number1;
	}
	
	int a;
	String name;
	
	public void display() {
		System.out.println(a+"-->"+name);
	}
	public void display2() {
		System.out.println("My name is "+name+" My age is "+a);
	}

	public static void main(String[] args) {
		construct cons=new construct(1000);
		cons.display();
		construct cons1=new construct("Girinath",123);
		cons1.display2();
		
	}
}
