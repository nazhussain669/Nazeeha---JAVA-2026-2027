package javaPack;

public class Arrays {

	public static void main(String[] args) {
		
		//create & give specify values into the array
		int[] testGrades = {88, 92, 79, 95};
		
		// index values
		int first = testGrades[0];
		int last = testGrades[testGrades.length - 1];
		testGrades[2] = 85;
		
		System.out.println("first grade: " + first + " last grade: " + last);
		
		//for loop
		for (int i = 0; i < testGrades.length; i++)
		{
			testGrades[i] = testGrades[i] + 5;
		}
		
		for(int i=0; i < testGrades.length; i++)
	    {
			testGrades[i] = testGrades[i] + 5;
	    }
		
		System.out.println("Bonus points + Grade: " + testGrades[i]);
		
		//calculate sum of grades
		int sum = 0;
		for (int grade : testGrades) 
		{
			sum = sum + grade;
		}
		
		double average = (double) sum / testGrades.length;
		
		//check
		int[] data = {10, 20, 30, 40};
		for (int i = 1; i < data.length; i++)
		{
			data[i] = data[i] + data[i-1];
		}
		
		System.out.println(data[3]);

	}

}
