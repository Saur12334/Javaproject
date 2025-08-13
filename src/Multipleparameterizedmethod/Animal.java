// Declaration of multiple parameterized method

package Multipleparameterizedmethod;

public class Animal {

	
	public void printSum(int a, int b) {
		int sum = a+b;
		System.out.println("Sum is :" + sum);
		
	}
	
	public void printName() {
		System.out.println("I am parameterized method");
	}
	
	public void printMultiply(int c, int d) {
		int multiply = c*d;
		System.out.println("Sum is: " + multiply);
	}
	
     public void printMinus(int e, int f) {
    	 int minus = e-f;
    	 System.out.println("Sum is :" + minus);
     }
     
     public void printSubtraction(int g, int h) {
    	 int subtract = g-h;
    	 System.out.println("Sum is  :" +subtract);
     }
    
}
