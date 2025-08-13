package Constructor3;

public class Animal {

	public int age ;
	public int pincode;
	public long  mobileno;
	
	
	public Animal (int age, int pincode,long mobileno) {
		this.age = age;           //  this.(global variable) = Local variable
		this.pincode = pincode;
		this.mobileno = mobileno;
		
		
	}
	
	public void getName() {
	System.out.println(age);
	System.out.println(pincode);
	System.out.println(mobileno);
	
	
	}
}
