package Exercisetwoclasscommunication;

public class Demo {

	public static void main(String[] args) {
	
		
		Teacher t = new Teacher();
		t.printTeacherName();
        t.printTeacherAddress();
        
        Student s = new Student();
        s.printStudentName();
        s.printStudentAddress();
        s.printStudentMarks();
	}

}
