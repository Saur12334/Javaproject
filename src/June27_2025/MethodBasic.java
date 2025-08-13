package June27_2025;

public class MethodBasic {

	public static void main(String[] args) {
	
		System.out.println("Start");
		System.out.println("End");
		
		MethodBasic m = new MethodBasic();              // Object creation
		m.getName();                                    //  Using reference variable "m" to calling the customized method "getName" 
		m.getAge();
	}
 
	public void getName() {                             // customized method means which is created from us
		
		System.out.println("I am in getName method");
		
	}
	
	public void getAge() {
		
		System.out.println("I am in getAge method");
	}
}
