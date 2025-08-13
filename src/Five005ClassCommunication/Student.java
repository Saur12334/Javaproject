package Five005ClassCommunication;


public class Student {
 
	int rollNo = 54231;
	
	public void getStudentName() {
		
	System.out.println(rollNo);
	System.out.println("Shree");
	
	
	Branch b = new Branch ();
	b.getBranch();
	
	Grades g = new Grades();
	g.isPassedorFailed();
	
	 Address a = new Address();
	a.getCompleteAddress();
	}
}
