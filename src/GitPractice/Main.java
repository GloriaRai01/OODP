package GitPractice;

public class Main {

}

class Student{
	int marks;
	String name;
	String module;
}

class marks{
	Student s = new Student();
	public void callMarks() {
		System.out.println("Marks: "+s.marks);
	}
}