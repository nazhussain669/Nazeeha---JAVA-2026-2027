package javaPack;

public class StudentGrade {

	private String studentName;
	private int studentId;
	private double score;

	public StudentGrade() {
		runGradebook();
	}

	public StudentGrade(String studentName, int studentId, double score) {
		this.studentName = studentName;
		this.studentId = studentId;
		this.score = score;
	}

	public char getLetterGrade() {
		if (this.score >= 90.0) {
			return 'A';
		} else if (this.score >= 80.0) {
			return 'B';
		} else if (this.score >= 70.0) {
			return 'C';
		} else if (this.score >= 60.0) {
			return 'D';
		} else {
			return 'F';
		}
	}

	public void printReportRow() {
		System.out.println("ID: " + this.studentId + " | " + this.studentName + " | Score: " + this.score + "% (" + getLetterGrade() + ")");
	}

	public double getScore() {
		return this.score;
	}

	public String getStudentName() {
		return this.studentName;
	}

	public void runGradebook() {
		StudentGrade[] roster = {
			new StudentGrade("Natasha Romanoff", 2574, 97.5),
			new StudentGrade("Peter Parker", 2693, 73.0),
			new StudentGrade("Bruce Banner", 2018, 82.5)
		};

		System.out.println("FINAL EXAM ROSTER");
		double total = 0;
		double topScore = roster[0].getScore();
		String topName = roster[0].getStudentName();
		int passed = 0;

		for (int i = 0; i < roster.length; i++) {
			roster[i].printReportRow();
			double marks = roster[i].getScore();
			total = total + marks;

			if (marks > topScore) {
				topScore = marks;
				topName = roster[i].getStudentName();
			}
			if (marks >= 60.0) {
				passed++;
			}
		}

		double average = total / roster.length;

		System.out.println("\nCLASS SUMMARY");
		System.out.println("Class Average: " + average + "%");
		System.out.println("Top Performer: " + topName + " (" + topScore + "%)");
		System.out.println("Passing Rate: " + passed + " of " + roster.length + " students passed");
	}
}
