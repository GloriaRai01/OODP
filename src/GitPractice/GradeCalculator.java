package GitPractice;

public class GradeCalculator {
	public static void main(String[] args) {
		GradeCalculator g = new GradeCalculator();
		g.calculator();
	}
	
	int mark1=70;
	int mark2=60;
	int mark4=80;
	int mark3=40;
	int mark5=90;
	
	public void calculator() {
		int total = (mark1+mark2+mark3+mark4+mark5);
		
		int avg = total / 5;
		System.out.println("Average marks of 5 students: "+avg);
	}
}

