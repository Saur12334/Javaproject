package CombinationsOfMethods;

public class Demo {

	public static void main(String[] args) {
		Animal a = new Animal();
		a.getName("Irise classes");

		int share = a.getShare(1206);
		System.out.println(share);
		
		String updatedName = a.getUpdatedName("Saurabh");
		System.out.println(updatedName);
	}
	 

}
