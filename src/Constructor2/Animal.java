package Constructor2;

public class Animal {

	public int studentAge;   // Global variable 
	
	public Animal(int age) {
		studentAge = age;     // Local Variable
	}
	
	public void getDetails() {        // customized method
		System.out.println(studentAge);
	}
}

// Parameterized constructor is used to assign local variable value to global variable.