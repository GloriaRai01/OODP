package GitPractice;

public class Main {
	public static void main(String[] args) {
		marks m = new marks();
		m.callMarks();
	}
}

class Student{
	int marks;
	String name;
	String module;
}

class marks{
	Student s = new Student();
	s.marks = 70;
	public void callMarks() {
		System.out.println("Marks: "+s.marks);
	}
}