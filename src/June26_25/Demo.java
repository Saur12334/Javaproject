package June26_25;

public class Demo {

	 public int rollNo = 103;   // Global variable or instance variable

	public static void main (String[] args){
	int age = 15;   // Local variable
	System.out.println(age);

	Demo d = new Demo();  // "object creation ->  ClassName  ReferenceVariable = new ClassName();
	System.out.println(d.rollNo);

	}

	}


