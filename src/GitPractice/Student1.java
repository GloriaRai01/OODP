package GitPractice;

public class Student1 {
	public static void main(String[] args) {
		Student1 s = new Student1();
		s.setName("Mira");
		s.setAge(32);
		System.out.println("Name: "+s.getName());
		System.out.println("Age: "+s.getAge());
	}
	
	private String name;
	private int age;
	
	Student1(){
		
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name =name;
	}
	
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		this.age =age;
	}
	
}
