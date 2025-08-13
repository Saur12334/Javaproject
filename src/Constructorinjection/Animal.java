package Constructorinjection;

public class Animal {

	public int a;
	public int b;
	
	public Animal(int a, int b) {
		this.a = a;
		this.b = b;
		
	}
	
	public void printSum() {
		int sum = a+b;
		System.out.println("Sum is :" + sum);
		
	}
	public void printDivision() {
		int sum = a/b;
		System.out.println("Sum is :" + sum);
	}
	
	public void printMultiply() {
		int sum = a*b;
		System.out.println("Sum is :" + sum);
	}
	
	public void printSubtraction() {
		int sum = a-b;
		System.out.println("Sum is :" + sum);
}
}
