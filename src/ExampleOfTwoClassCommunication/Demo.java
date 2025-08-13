package ExampleOfTwoClassCommunication;

public class Demo {

	public static void main(String[] args) {
		Animal a = new Animal();
		
		System.out.println(a.s);
        System.out.println(a.age);
        
	    a.printColor();
	    
	    int height = a.printHeight();
	    System.out.println(height);
	    
	    a.printSantuary("Tadoba");
	    
	    a.canfly("can not fly");
	    
	   int sum = a.getSum(23,54);
	   System.out.println(sum);
	   
	    String city = a.getCity();
	    System.out.println(city);
	    
	    String xyz = a.getSomething(123, "apple");
	    System.out.println(xyz);
}
	
	

	   

}