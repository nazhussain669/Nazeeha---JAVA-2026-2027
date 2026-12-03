package javaPack;

public class Student {
	
	String name;
	int gradeLevel;
	double gpa;
	
	public Student()
	{
		//needs a default constrcutor with no parameters;
		//no value is passed no name=null, gradeLevel=0, gpa=0.0
		//parameterized-give specific values
	}
		
	public Student(String name, int gradeLevel, double gpa)
	{
		this.name = name;
		this.gradeLevel = gradeLevel;
		this.gpa = gpa;
	}
		
	public void printSummary()
	{
		System.out.println(this.name + " (Grade " + this.gradeLevel + ") - GPA: " + this.gpa);
	}

}
