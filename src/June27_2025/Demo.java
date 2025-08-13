package June27_2025;

public class Demo {

	int a = 234;   // Global or instance variable
	

	public static void main(String[] args) {
	
     Integer b = 43;  // b is variable of integer object  (Local variable)  ( Its also called wrapper class int datatype)
     System.out.println(b);
     
    int c = 21;    // (Local variable)  c is variable of int datatype
    System.out.println(c);
    
    Demo d = new Demo();  // object creation
    
    System.out.println(d.a);
	}

}
