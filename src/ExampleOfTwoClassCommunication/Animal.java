package ExampleOfTwoClassCommunication;

public class Animal {

	String s = "Lion";
	int age = 12;
	
	// void non-parameterized method
	public void printColor() {
		System.out.println("Yellow");
	}
	// non-parameterized return method
	public int printHeight() {
		int height = 5;
		return height;
	}
	// void parameterized method
	public void printSantuary(String Santuary ) {
		System.out.println( Santuary );
	}
	// void parameterized method
	public void canfly(String a) {
		System.out.println(a);
	}
	
	// parameterized return method
	public int getSum(int a, int b) {
		int sum = a+b;
		return sum;
		
	}
	// non-apameterized return method
	public String getCity() {
		String city = "Akola";
		return city;
		
	}
	
	public String  getSomething(int abc, String efg) {
		String xyz = "Pratik";
		return efg;
		
	}
	}


