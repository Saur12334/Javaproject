package July01_2025;

public class Demo {

	public static void main(String[] args) {
	
		  System.out.println("Saurabh");
		
		Demo d = new Demo();   // object creation
		d.printSum();         // calling customizes method from reference variable
		
	}

	public void printSum() {       // customized method
		
		int a = 35;               // "a" is variable 
		int b = 23;              //  "b" is variable
		int sum = a+b;
		System.out.println(sum);
		
	}
}
