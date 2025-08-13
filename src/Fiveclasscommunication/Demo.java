package Fiveclasscommunication;  //  Object created in different class

public class Demo {

	public static void main(String[] args) {
		
       Student s = new Student();
       s.getStudentName();
       
       Branch b = new Branch();
       b.getBranch();
       
       Grades g = new Grades();
       g.isPassedorFailed();
       
       Address a = new Address();
       a.getCompleteAddress();
	}

}
