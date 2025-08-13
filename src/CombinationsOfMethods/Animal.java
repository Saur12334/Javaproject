package CombinationsOfMethods;

public class Animal {

	public void getName(String name) {
		name = "Thusday";
		System.out.println(name);
	}
	
	public int getShare (int income) {
		int share = income/2;
		return share ;
	}
	
	public String getUpdatedName(String name) {
		String newName = "Irise" + name;
		return newName;
		
	}
}
