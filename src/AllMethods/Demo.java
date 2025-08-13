package AllMethods;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Animal a = new Animal();
    a.printName();
    
    a.printDesignation("Software Engineer");
    
    double salary = a.getSalary();
    		System.out.println(salary);
    
    String city = a.getCity("Delhi");
    		System.out.println(city);
	}

}
