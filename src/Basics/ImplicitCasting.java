package Basics;

public class ImplicitCasting {  //  short-> int -> long -> float -> double->
	
	public static void main(String[] args) {
		
	//	short s = 23468;
	//	int i = s;
	//	System.out.println(i);
		
		int c = 87654321;
		long l = c;
		System.out.println(l);
		
		long k = 987654321888775544l;
		float f = k;
		System.out.println(f);
		
		float h = 87564321980768866554433221122336689658f;
		double d = h;
		System.out.println(d);
		
		int a = 31;
		double b = a;
		System.out.println(b);

		short j = 7119;
		long q = j;
		System.out.println(q);
		
		long w = 987612345;
		float v =w;
		System.out.println(v);
		
		float percent =  95.09f;
		double petcentage = (double) percent;
		System.out.println(petcentage);
	}

}
