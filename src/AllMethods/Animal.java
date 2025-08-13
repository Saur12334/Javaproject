package AllMethods;

public class Animal {

	
	// void non-parameterized
	public void printName() {
		System.out.println("Saurabh");
	}
	
	// void parameterized
	public void printDesignation( String designation) {
		System.out.println(designation);
	}
	
	// return non-parameterized
	public double getSalary() {
		double salary = 134.56;
		return salary;
	}
	
	// return parameterized
	public String getCity(String city) {
		city = "Amravati";
		return city;
	}
}
